package itch.tpw.convenios.servicio;

import java.util.List;
import itch.tpw.convenios.dto.ConvenioDto;

public interface ConvenioServicio {
    ConvenioDto createConvenio(ConvenioDto convenioDto);
    
    ConvenioDto getConvenioById(Long id);
    
    ConvenioDto getConvenioConAsesores(Long id);
    
    List<ConvenioDto> getAllConvenios();

    ConvenioDto updateConvenio(Long id, ConvenioDto updateConvenio);
    
    void deleteConvenio(Long id);
}

