package co.edu.udec.smoreno.hexagonal.core.service;

import co.edu.udec.smoreno.hexagonal.core.domin.exception.NotFoundException;
import co.edu.udec.smoreno.hexagonal.core.domin.exception.ValidationException;
import co.edu.udec.smoreno.hexagonal.core.domin.users.Email;
import co.edu.udec.smoreno.hexagonal.core.domin.users.PasswordHash;
import co.edu.udec.smoreno.hexagonal.core.domin.users.Role;
import co.edu.udec.smoreno.hexagonal.core.domin.users.UserId;
import co.edu.udec.smoreno.hexagonal.core.domin.users.UserName;
import co.edu.udec.smoreno.hexagonal.core.domin.users.Usuario;
import co.edu.udec.smoreno.hexagonal.core.port.PasswordHasherPort;
import co.edu.udec.smoreno.hexagonal.core.port.UsuarioRepository;
import co.edu.udec.smoreno.hexagonal.core.service.dto.UsuarioDto;
import co.edu.udec.smoreno.hexagonal.core.service.mappers.UsuarioServiceMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class UsuarioService {
    
    private final UsuarioRepository usuarioRepository;
    private final PasswordHasherPort passwordHasher;
    
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordHasherPort passwordHasher) {
        this.usuarioRepository = usuarioRepository;
        this.passwordHasher = passwordHasher;
    }
    
    public UsuarioDto createUsuario(String userName, String email, String password, String role) {
        Email emailVo = new Email(email);
        UserName userNameVo = new UserName(userName);
        Role roleVo = resolveRole(role);
        
        if (usuarioRepository.existsByEmail(emailVo)) {
            throw new ValidationException("El email ya está registrado");
        }
        
        if (usuarioRepository.existsByUserName(userNameVo)) {
            throw new ValidationException("El nombre de usuario ya está en uso");
        }
        
        String passwordHash = passwordHasher.hash(password);
        Usuario usuario = Usuario.create(userNameVo, emailVo, new PasswordHash(passwordHash), roleVo);
        usuario = usuarioRepository.save(usuario);
        
        return UsuarioServiceMapper.INSTANCE.toDto(usuario);
    }
    
    @Transactional(readOnly = true)
    public UsuarioDto getUsuarioById(UUID id) {
        Usuario usuario = usuarioRepository.findById(new UserId(id))
                .orElseThrow(() -> new NotFoundException("Usuario", id));
        return UsuarioServiceMapper.INSTANCE.toDto(usuario);
    }
    
    @Transactional(readOnly = true)
    public Page<UsuarioDto> getAllUsuarios(Pageable pageable) {
        Page<Usuario> usuarios = usuarioRepository.findAll(pageable);
        return usuarios.map(UsuarioServiceMapper.INSTANCE::toDto);
    }
    
    public UsuarioDto updateUsuario(UUID id, String userName, String email, String role, Boolean isActive) {
        Usuario usuario = usuarioRepository.findById(new UserId(id))
                .orElseThrow(() -> new NotFoundException("Usuario", id));
        
        if (userName != null) {
            UserName newUserName = new UserName(userName);
            if (usuarioRepository.existsByUserName(newUserName) &&
                !usuario.getUserName().equals(newUserName)) {
                throw new ValidationException("El nombre de usuario ya está en uso");
            }
            usuario.rename(newUserName);
        }
        
        if (email != null) {
            Email newEmail = new Email(email);
            if (usuarioRepository.existsByEmail(newEmail) &&
                !usuario.getEmail().equals(newEmail)) {
                throw new ValidationException("El email ya está registrado");
            }
            usuario.updateEmail(newEmail);
        }
        
        if (role != null) {
            usuario.assignRole(new Role(role));
        }
        
        if (isActive != null) {
            if (isActive && !usuario.isActive()) {
                usuario.reactivate();
            } else if (!isActive && usuario.isActive()) {
                usuario.deactivate();
            }
        }
        
        usuario = usuarioRepository.save(usuario);
        return UsuarioServiceMapper.INSTANCE.toDto(usuario);
    }
    
    public void deleteUsuario(UUID id) {
        Usuario usuario = usuarioRepository.findById(new UserId(id))
                .orElseThrow(() -> new NotFoundException("Usuario", id));
        usuarioRepository.delete(usuario.getId());
    }
    
    @Transactional(readOnly = true)
    public UsuarioDto getCurrentUsuario(UUID userId) {
        return getUsuarioById(userId);
    }
    
    private Role resolveRole(String role) {
        return new Role(role != null ? role : "User");
    }
}
