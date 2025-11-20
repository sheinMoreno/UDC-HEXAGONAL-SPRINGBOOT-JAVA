package co.edu.udec.smoreno.hexagonal.core.port;

import co.edu.udec.smoreno.hexagonal.core.domin.users.Email;
import co.edu.udec.smoreno.hexagonal.core.domin.users.UserId;
import co.edu.udec.smoreno.hexagonal.core.domin.users.UserName;
import co.edu.udec.smoreno.hexagonal.core.domin.users.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {
    Usuario save(Usuario usuario);
    
    Optional<Usuario> findById(UserId id);
    
    Optional<Usuario> findByEmail(Email email);
    
    Optional<Usuario> findByUserName(UserName userName);
    
    List<Usuario> findAll();
    
    Page<Usuario> findAll(Pageable pageable);
    
    void delete(UserId id);
    
    boolean existsByEmail(Email email);
    
    boolean existsByUserName(UserName userName);
    
    /**
     * Comprobaci��n combinada de unicidad para email y nombre de usuario.
     */
    default boolean existsByEmailOrUserName(Email email, UserName userName) {
        return existsByEmail(email) || existsByUserName(userName);
    }
}

