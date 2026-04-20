package itch.tpw.convenios.servicio.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import itch.tpw.convenios.dto.AsesorExternoDto;
import itch.tpw.convenios.excepcion.ResourceNotFoundException;
import itch.tpw.convenios.mappear.AsesorExternoMappear;
import itch.tpw.convenios.modelo.AsesorExterno;
import itch.tpw.convenios.modelo.Empresa;
import itch.tpw.convenios.repositorio.AsesorExternoRepositorio;
import itch.tpw.convenios.repositorio.EmpresaRepositorio;
import itch.tpw.convenios.servicio.AsesorExternoServicio;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AsesorExternoServicioImp implements AsesorExternoServicio {

    private AsesorExternoRepositorio asesorRepositorio;
    private EmpresaRepositorio empresaRepositorio;

    @Override
    public AsesorExternoDto createAsesorExterno(AsesorExternoDto asesorDto) {
        Empresa empresa = empresaRepositorio.findById(asesorDto.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + asesorDto.getEmpresaId()));

        AsesorExterno asesor = AsesorExternoMappear.mapToAsesorExterno(asesorDto);
        
        asesor.setEmpresa(empresa);

        AsesorExterno savedAsesor = asesorRepositorio.save(asesor);
        
        return AsesorExternoMappear.mapToAsesorExternoDto(savedAsesor);
    }

    @Override
    public AsesorExternoDto getAsesorExternoById(Long id) {
        AsesorExterno asesor = asesorRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Asesor con ID: " + id));
        return AsesorExternoMappear.mapToAsesorExternoDto(asesor);
    }

    @Override
    public List<AsesorExternoDto> getAllAsesoresExternos() {
        return asesorRepositorio.findAll().stream().map(asesor -> {
            AsesorExternoDto dto = AsesorExternoMappear.mapToAsesorExternoDto(asesor);
            dto.setNombreEmpresa(asesor.getEmpresa().getNombreEmpresa());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public AsesorExternoDto getAsesoresByAlumnoId(Long alumnoId) {
        AsesorExterno asesor = asesorRepositorio.findByAlumnoId(alumnoId);
        if (asesor != null) {
            AsesorExternoDto dto = AsesorExternoMappear.mapToAsesorExternoDto(asesor);
            dto.setNombreEmpresa(asesor.getEmpresa().getNombreEmpresa());
            return dto;
        } else {
            throw new ResourceNotFoundException("No se encontró asesor asignado para el alumno ID: " + alumnoId);
        }
    }

    @Override
    public AsesorExternoDto updateAsesorExterno(Long id, AsesorExternoDto updateAsesor) {
        AsesorExterno asesor = asesorRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Asesor con ID: " + id));

        if (updateAsesor.getEmpresaId() != null) {
            Empresa empresa = empresaRepositorio.findById(updateAsesor.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada con ID: " + updateAsesor.getEmpresaId()));
            asesor.setEmpresa(empresa);
        }

        asesor.setNombre(updateAsesor.getNombre());
        asesor.setPuesto(updateAsesor.getPuesto());
        asesor.setCorreo(updateAsesor.getCorreo());
        asesor.setTelefono(updateAsesor.getTelefono());
        asesor.setFoto(updateAsesor.getFoto());
        asesor.setAlumnoId(updateAsesor.getAlumnoId());

        AsesorExterno updatedObj = asesorRepositorio.save(asesor);
        return AsesorExternoMappear.mapToAsesorExternoDto(updatedObj);
    }

    @Override
    public void deleteAsesorExterno(Long id) {
        AsesorExterno asesor = asesorRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Asesor con ID: " + id));
        asesorRepositorio.delete(asesor);
    }
}