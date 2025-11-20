package co.edu.udec.smoreno.hexagonal.core.service;

import co.edu.udec.smoreno.hexagonal.core.domin.exception.NotFoundException;
import co.edu.udec.smoreno.hexagonal.core.domin.exception.ValidationException;
import co.edu.udec.smoreno.hexagonal.core.domin.users.Email;
import co.edu.udec.smoreno.hexagonal.core.domin.users.PasswordHash;
import co.edu.udec.smoreno.hexagonal.core.domin.users.Role;
import co.edu.udec.smoreno.hexagonal.core.domin.users.UserId;
import co.edu.udec.smoreno.hexagonal.core.domin.users.UserName;
import co.edu.udec.smoreno.hexagonal.core.domin.users.Usuario;
import co.edu.udec.smoreno.hexagonal.core.port.EmailSenderPort;
import co.edu.udec.smoreno.hexagonal.core.port.PasswordHasherPort;
import co.edu.udec.smoreno.hexagonal.core.port.PasswordResetTokenStore;
import co.edu.udec.smoreno.hexagonal.core.port.TokenBlacklistStore;
import co.edu.udec.smoreno.hexagonal.core.port.TokenIssuerPort;
import co.edu.udec.smoreno.hexagonal.core.port.UsuarioRepository;
import co.edu.udec.smoreno.hexagonal.core.service.dto.ForgotPasswordRequest;
import co.edu.udec.smoreno.hexagonal.core.service.dto.LoginRequest;
import co.edu.udec.smoreno.hexagonal.core.service.dto.LoginResponse;
import co.edu.udec.smoreno.hexagonal.core.service.dto.RegisterRequest;
import co.edu.udec.smoreno.hexagonal.core.service.dto.ResetPasswordRequest;
import co.edu.udec.smoreno.hexagonal.core.service.dto.UsuarioDto;
import co.edu.udec.smoreno.hexagonal.core.service.mappers.UsuarioServiceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class AuthService {
    
    private final UsuarioRepository usuarioRepository;
    private final PasswordHasherPort passwordHasher;
    private final TokenIssuerPort tokenIssuer;
    private final TokenBlacklistStore tokenBlacklistStore;
    private final PasswordResetTokenStore passwordResetTokenStore;
    private final EmailSenderPort emailSender;
    
    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordHasherPort passwordHasher,
            TokenIssuerPort tokenIssuer,
            TokenBlacklistStore tokenBlacklistStore,
            PasswordResetTokenStore passwordResetTokenStore,
            EmailSenderPort emailSender) {
        this.usuarioRepository = usuarioRepository;
        this.passwordHasher = passwordHasher;
        this.tokenIssuer = tokenIssuer;
        this.tokenBlacklistStore = tokenBlacklistStore;
        this.passwordResetTokenStore = passwordResetTokenStore;
        this.emailSender = emailSender;
    }
    
    public LoginResponse login(LoginRequest request) {
        Email email = new Email(request.getEmail());
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ValidationException("Credenciales inválidas"));
        
        ensureUsuarioActivo(usuario);
        
        if (!passwordHasher.verify(request.getPassword(), usuario.getPasswordHash().getValue())) {
            throw new ValidationException("Credenciales inválidas");
        }
        
        String token = tokenIssuer.generateToken(
                usuario.getId().getValue(),
                usuario.getUserName().getValue(),
                usuario.getRole().getValue()
        );
        
        return LoginResponse.builder()
                .accessToken(token)
                .userId(usuario.getId().getValue())
                .userName(usuario.getUserName().getValue())
                .email(usuario.getEmail().getValue())
                .role(usuario.getRole().getValue())
                .build();
    }
    
    public UsuarioDto register(RegisterRequest request) {
        Email email = new Email(request.getEmail());
        UserName userName = new UserName(request.getUserName());
        Role role = resolveRole(request.getRole());
        
        if (usuarioRepository.existsByEmail(email)) {
            throw new ValidationException("El email ya está registrado");
        }
        
        if (usuarioRepository.existsByUserName(userName)) {
            throw new ValidationException("El nombre de usuario ya está en uso");
        }
        
        String passwordHash = passwordHasher.hash(request.getPassword());
        Usuario usuario = Usuario.create(
                userName,
                email,
                new PasswordHash(passwordHash),
                role
        );
        
        usuario = usuarioRepository.save(usuario);
        
        return UsuarioServiceMapper.INSTANCE.toDto(usuario);
    }
    
    public void logout(String token) {
        if (token == null) {
            return;
        }
        if (!tokenIssuer.validateToken(token)) {
            return;
        }
        long expirationTime = tokenIssuer.getExpirationTimeFromToken(token);
        tokenBlacklistStore.addToken(token, expirationTime);
    }
    
    public void forgotPassword(ForgotPasswordRequest request) {
        Email email = new Email(request.getEmail());
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Usuario", request.getEmail()));
        
        ensureUsuarioActivo(usuario);
        
        // Generar token de reseteo
        String resetToken = UUID.randomUUID().toString();
        long expirationTime = System.currentTimeMillis() + (60 * 60 * 1000); // 1 hora
        
        passwordResetTokenStore.saveResetToken(usuario.getId().getValue(), resetToken, expirationTime);
        
        // Enviar email
        String subject = "Recuperación de Contraseña";
        String body = String.format(
                "Hola,\n\n" +
                "Has solicitado recuperar tu contraseña. Usa el siguiente token para resetearla:\n\n" +
                "Token: %s\n\n" +
                "Este token expirará en 1 hora.\n\n" +
                "Si no solicitaste este cambio, ignora este email.\n\n" +
                "Saludos,\n" +
                "Equipo de Soporte",
                resetToken
        );
        emailSender.sendEmail(usuario.getEmail().getValue(), subject, body);
    }
    
    public void resetPassword(ResetPasswordRequest request) {
        if (!passwordResetTokenStore.isValidToken(request.getToken())) {
            throw new ValidationException("Token inválido o expirado");
        }
        
        UUID userId = passwordResetTokenStore.getUserIdByToken(request.getToken());
        if (userId == null) {
            throw new ValidationException("Token inválido");
        }
        
        Usuario usuario = usuarioRepository.findById(new UserId(userId))
                .orElseThrow(() -> new NotFoundException("Usuario", userId));
        
        String newPasswordHash = passwordHasher.hash(request.getNewPassword());
        usuario.changePassword(new PasswordHash(newPasswordHash));
        
        usuarioRepository.save(usuario);
        passwordResetTokenStore.deleteToken(request.getToken());
    }
    
    private void ensureUsuarioActivo(Usuario usuario) {
        if (!usuario.isActive()) {
            throw new ValidationException("Usuario inactivo");
        }
    }
    
    private Role resolveRole(String role) {
        return new Role(role != null ? role : "User");
    }
}
