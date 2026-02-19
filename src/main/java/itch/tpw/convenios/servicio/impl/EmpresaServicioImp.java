package itch.tpw.convenios.servicio.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import itch.tpw.convenios.dto.AsesorExternoDto;
import itch.tpw.convenios.dto.ConvenioDto;
import itch.tpw.convenios.dto.EmpresaDto;
import itch.tpw.convenios.excepcion.ResourceNotFoundException;
import itch.tpw.convenios.mappear.AsesorExternoMappear;
import itch.tpw.convenios.mappear.ConvenioMappear;
import itch.tpw.convenios.mappear.EmpresaMappear;
import itch.tpw.convenios.modelo.AsesorExterno;
import itch.tpw.convenios.modelo.Convenio;
import itch.tpw.convenios.modelo.Empresa;
import itch.tpw.convenios.repositorio.AsesorExternoRepositorio;
import itch.tpw.convenios.repositorio.ConvenioRepositorio;
import itch.tpw.convenios.repositorio.EmpresaRepositorio;
import itch.tpw.convenios.servicio.EmpresaServicio;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmpresaServicioImp implements EmpresaServicio {

    private EmpresaRepositorio empresaRepositorio;
    private ConvenioRepositorio convenioRepositorio;
    private AsesorExternoRepositorio asesorExternoRepositorio;

    @Override
    public EmpresaDto createEmpresa(EmpresaDto empresaDto) {
        Empresa empresa = EmpresaMappear.mapToEmpresa(empresaDto);
        Empresa savedEmpresa = empresaRepositorio.save(empresa);
        return EmpresaMappear.mapToEmpresaDto(savedEmpresa);
    }

    @Override
    public EmpresaDto getEmpresaById(Long id) {
        Empresa empresa = empresaRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Empresa con el ID: " + id));
        
        return EmpresaMappear.mapToEmpresaDto(empresa);
    }

    @Override
    public EmpresaDto getEmpresaConConvenios(Long id) {
        Empresa empresa = empresaRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Empresa con el ID: " + id));
        
        EmpresaDto empresaDto = EmpresaMappear.mapToEmpresaDto(empresa);

        List<Convenio> convenios = convenioRepositorio.findByEmpresa_Id(id);
        List<ConvenioDto> conveniosDto = convenios.stream()
                .map(ConvenioMappear::mapToConvenioDto)
                .collect(Collectors.toList());
        
        empresaDto.setConvenios(conveniosDto);
        
        return empresaDto;
    }

    // --- NUEVO: Método específico para Asesores ---
    @Override
    public EmpresaDto getEmpresaConAsesores(Long id) {
        Empresa empresa = empresaRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Empresa con el ID: " + id));
        
        EmpresaDto empresaDto = EmpresaMappear.mapToEmpresaDto(empresa);

        // 2. Buscamos SOLO sus asesores
        List<AsesorExterno> asesores = asesorExternoRepositorio.findByEmpresa_Id(id);
        List<AsesorExternoDto> asesoresDto = asesores.stream()
                .map(AsesorExternoMappear::mapToAsesorExternoDto)
                .collect(Collectors.toList());
        
        // 3. Asignamos la lista
        empresaDto.setAsesores(asesoresDto);

        return empresaDto;
    }

    @Override
    public List<EmpresaDto> getAllEmpresas() {
        // Lista general (solo datos básicos para no saturar)
        return empresaRepositorio.findAll().stream()
                .map(EmpresaMappear::mapToEmpresaDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmpresaDto updateEmpresa(Long id, EmpresaDto updateEmpresa) {
        Empresa empresa = empresaRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Empresa con el ID: " + id));

        empresa.setNombreEmpresa(updateEmpresa.getNombreEmpresa());
        empresa.setRfc(updateEmpresa.getRfc());
        empresa.setDireccion(updateEmpresa.getDireccion());
        empresa.setTelefono(updateEmpresa.getTelefono());
        empresa.setCorreoContacto(updateEmpresa.getCorreoContacto());

        Empresa updatedEmpresaObj = empresaRepositorio.save(empresa);
        return EmpresaMappear.mapToEmpresaDto(updatedEmpresaObj);
    }

    @Override
    public void deleteEmpresa(Long id) {
        Empresa empresa = empresaRepositorio.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe Empresa con el ID: " + id));
        empresaRepositorio.delete(empresa);
    }
}