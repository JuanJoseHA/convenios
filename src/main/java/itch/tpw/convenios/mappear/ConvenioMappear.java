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
                convenio.getEmpresa().getId(), // ID de la Empresa
                null, // nombreEmpresa (se llena en el Service)
                null  // Lista de asesores (se llena en el Service)
        );
    }

    public static Convenio mapToConvenio(ConvenioDto convenioDto) {
        return new Convenio(
                convenioDto.getId(),
                convenioDto.getNumeroConvenio(),
                convenioDto.getFechaFirma(),
                convenioDto.getFechaInicio(),
                convenioDto.getFechaFin(),
                null, // La entidad Empresa se asigna en el Service
                null  // La lista de Asesores se asigna en el Service
        );
    }
}