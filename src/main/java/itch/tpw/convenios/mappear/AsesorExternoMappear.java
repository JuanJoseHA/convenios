package itch.tpw.convenios.mappear;

import itch.tpw.convenios.dto.AsesorExternoDto;
import itch.tpw.convenios.modelo.AsesorExterno;

public class AsesorExternoMappear {

    public static AsesorExternoDto mapToAsesorExternoDto(AsesorExterno asesor) {
        return new AsesorExternoDto(
                asesor.getId(),
                asesor.getNombre(),
                asesor.getPuesto(),
                asesor.getCorreo(),
                asesor.getTelefono(),
                asesor.getFoto(),
                asesor.getEmpresa().getId(), // Obtenemos solo el ID de la relación
                null // nombreEmpresa (se llena en el Service si es necesario)
        );
    }

    public static AsesorExterno mapToAsesorExterno(AsesorExternoDto asesorDto) {
        return new AsesorExterno(
                asesorDto.getId(),
                asesorDto.getNombre(),
                asesorDto.getPuesto(),
                asesorDto.getCorreo(),
                asesorDto.getTelefono(),
                asesorDto.getFoto(),
                null // La entidad Empresa se asigna en el Service
        );
    }
}