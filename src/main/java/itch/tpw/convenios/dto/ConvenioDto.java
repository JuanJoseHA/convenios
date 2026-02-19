package itch.tpw.convenios.dto;

import java.time.LocalDate;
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
public class ConvenioDto {
    private Long id;
    private String numeroConvenio;
    private LocalDate fechaFirma;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    
    // Para relacionar con Empresa (input)
    private Long empresaId;
    
    // Para mostrar nombre de la empresa (output opcional)
    private String nombreEmpresa;

    // Relación Muchos a Muchos
    private List<AsesorExternoDto> asesores;
}