package co.edu.udec.smoreno.hexagonal.core.service.mappers;

import co.edu.udec.smoreno.hexagonal.core.domin.users.Usuario;
import co.edu.udec.smoreno.hexagonal.core.service.dto.UsuarioDto;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-17T16:21:37-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.3 (Oracle Corporation)"
)
public class UsuarioServiceMapperImpl implements UsuarioServiceMapper {

    @Override
    public UsuarioDto toDto(Usuario domain) {
        if ( domain == null ) {
            return null;
        }

        UsuarioDto.UsuarioDtoBuilder usuarioDto = UsuarioDto.builder();

        usuarioDto.createdAt( domain.getCreatedAt() );
        usuarioDto.updatedAt( domain.getUpdatedAt() );

        usuarioDto.id( domain.getId().getValue() );
        usuarioDto.userName( domain.getUserName().getValue() );
        usuarioDto.email( domain.getEmail().getValue() );
        usuarioDto.role( domain.getRole().getValue() );

        return usuarioDto.build();
    }
}
