package itch.tpw.convenios.dto;

import java.util.List;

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
public class EmpresaDto {
    private Long id;
    private String nombreEmpresa;
    private String rfc;
    private String direccion;
    private String telefono;
    private String correoContacto;
    
    // Listas para mostrar relaciones (similar a cursos en AlumnoDto)
    private List<ConvenioDto> convenios;
    private List<AsesorExternoDto> asesores;
}