package itch.tpw.convenios.mappear;

import itch.tpw.convenios.dto.ConvenioDto;
import itch.tpw.convenios.modelo.Convenio;

public class ConvenioMappear {

    public static ConvenioDto mapToConvenioDto(Convenio convenio) {
        return new ConvenioDto(
                convenio.getId(),
                convenio.getNumeroConvenio(),
                convenio.getFechaFirma(),
                convenio.getFechaInicio(),
                convenio.getFechaFin(),
                convenio.getEmpresa().getId(), 
                null,
                null 
        );
    }

    public static Convenio mapToConvenio(ConvenioDto convenioDto) {
        return new Convenio(
                convenioDto.getId(),
                convenioDto.getNumeroConvenio(),
                convenioDto.getFechaFirma(),
                convenioDto.getFechaInicio(),
                convenioDto.getFechaFin(),
                null,
                null
        );
    }
}

