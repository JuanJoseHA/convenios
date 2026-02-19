package itch.tpw.convenios.servicio;

import java.util.List;
import itch.tpw.convenios.dto.AsesorExternoDto;

public interface AsesorExternoServicio {
    AsesorExternoDto createAsesorExterno(AsesorExternoDto asesorDto);
    
    AsesorExternoDto getAsesorExternoById(Long id);
    
    List<AsesorExternoDto> getAllAsesoresExternos();

    AsesorExternoDto updateAsesorExterno(Long id, AsesorExternoDto updateAsesor);
    
    void deleteAsesorExterno(Long id);
}