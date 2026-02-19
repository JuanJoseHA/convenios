package itch.tpw.convenios.servicio;

import java.util.List;
import itch.tpw.convenios.dto.EmpresaDto;

public interface EmpresaServicio {
    EmpresaDto createEmpresa(EmpresaDto empresaDto);
    
    EmpresaDto getEmpresaById(Long id);
    
    EmpresaDto getEmpresaConConvenios(Long id);

    EmpresaDto getEmpresaConAsesores(Long id);
    
    List<EmpresaDto> getAllEmpresas();

    EmpresaDto updateEmpresa(Long id, EmpresaDto empresaDto);
    
    void deleteEmpresa(Long id);
}