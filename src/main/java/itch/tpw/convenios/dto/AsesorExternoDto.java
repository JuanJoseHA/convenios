package itch.tpw.convenios.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AsesorExternoDto {
    private Long id;
    private String nombre;
    private String puesto;
    private String correo;
    private String telefono;
    private String foto;
    
    // Para relacionar con Empresa (input)
    private Long empresaId;
    
    // Para mostrar nombre de la empresa (output opcional)
    private String nombreEmpresa;
}