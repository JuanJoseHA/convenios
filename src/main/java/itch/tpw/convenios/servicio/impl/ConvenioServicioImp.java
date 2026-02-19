package itch.tpw.convenios.servicio.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import itch.tpw.convenios.dto.AsesorExternoDto;
import itch.tpw.convenios.dto.ConvenioDto;
import itch.tpw.convenios.excepcion.ResourceNotFoundException;
import itch.tpw.convenios.mappear.AsesorExternoMappear;
import itch.tpw.convenios.mappear.ConvenioMappear;
import itch.tpw.convenios.modelo.AsesorExterno;
import itch.tpw.convenios.modelo.Convenio;
import itch.tpw.convenios.modelo.Empresa;
import itch.tpw.convenios.repositorio.AsesorExternoRepositorio;
import itch.tpw.convenios.repositorio.ConvenioRepositorio;
import itch.tpw.convenios.repositorio.EmpresaRepositorio;
import itch.tpw.convenios.servicio.ConvenioServicio;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ConvenioServicioImp implements ConvenioServicio {

    private ConvenioRepositorio convenioRepositorio;
    private EmpresaRepositorio empresaRepositorio;
    private AsesorExternoRepositorio asesorRepositorio;

    @Override
    public ConvenioDto createConvenio(ConvenioDto convenioDto) {
        Empresa empresa = empresaRepositorio.findById(convenioDto.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + convenioDto.getEmpresaId()));

        Convenio convenio = ConvenioMappear.mapToConvenio(convenioDto);
        convenio.setEmpresa(empresa);

        Convenio savedConvenio = convenioRepositorio.save(convenio);
        return ConvenioMappear.mapToConvenioDto(savedConvenio);
    }

    @Override
    public ConvenioDto getConvenioById(Long id) {
        Convenio convenio = convenioRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Convenio con ID: " + id));
        
        return ConvenioMappear.mapToConvenioDto(convenio);
    }

    @Override
    @Transactional(readOnly = true)
    public ConvenioDto getConvenioConAsesores(Long id) {
        Convenio convenio = convenioRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Convenio con ID: " + id));
        
        ConvenioDto dto = ConvenioMappear.mapToConvenioDto(convenio);

        List<AsesorExternoDto> asesoresDto = convenio.getAsesores().stream()
                .map(AsesorExternoMappear::mapToAsesorExternoDto)
                .collect(Collectors.toList());
        
        dto.setAsesores(asesoresDto);
        
        return dto;
    }

    @Override
    public List<ConvenioDto> getAllConvenios() {
        return convenioRepositorio.findAll().stream().map(convenio -> {
            ConvenioDto dto = ConvenioMappear.mapToConvenioDto(convenio);
            dto.setNombreEmpresa(convenio.getEmpresa().getNombreEmpresa());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public ConvenioDto updateConvenio(Long id, ConvenioDto updateConvenio) {
        Convenio convenio = convenioRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Convenio con ID: " + id));

        if (updateConvenio.getEmpresaId() != null) {
            Empresa empresa = empresaRepositorio.findById(updateConvenio.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + updateConvenio.getEmpresaId()));
            convenio.setEmpresa(empresa);
        }

        convenio.setNumeroConvenio(updateConvenio.getNumeroConvenio());
        convenio.setFechaFirma(updateConvenio.getFechaFirma());
        convenio.setFechaInicio(updateConvenio.getFechaInicio());
        convenio.setFechaFin(updateConvenio.getFechaFin());

        if (updateConvenio.getAsesores() != null) {
            List<AsesorExterno> asesoresParaVincular = new ArrayList<>();
            
            for (AsesorExternoDto asesorDto : updateConvenio.getAsesores()) {
                AsesorExterno asesorFound = asesorRepositorio.findById(asesorDto.getId())
                        .orElseThrow(() -> new ResourceNotFoundException("Asesor no encontrado con ID: " + asesorDto.getId()));

                asesoresParaVincular.add(asesorFound);
            }
            convenio.setAsesores(asesoresParaVincular);
        }

        Convenio updatedObj = convenioRepositorio.save(convenio);
        return ConvenioMappear.mapToConvenioDto(updatedObj);
    }

    @Override
    public void deleteConvenio(Long id) {
        Convenio convenio = convenioRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Convenio con ID: " + id));
        convenioRepositorio.delete(convenio);
    }
}