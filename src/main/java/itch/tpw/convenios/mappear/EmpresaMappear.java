package itch.tpw.convenios.mappear;

import itch.tpw.convenios.dto.EmpresaDto;
import itch.tpw.convenios.modelo.Empresa;

public class EmpresaMappear {

    public static EmpresaDto mapToEmpresaDto(Empresa empresa) {
        return new EmpresaDto(
                empresa.getId(),
                empresa.getNombreEmpresa(),
                empresa.getRfc(),
                empresa.getDireccion(),
                empresa.getTelefono(),
                empresa.getCorreoContacto(),
                null, // Lista de convenios (se llena en el Service si se requiere)
                null  // Lista de asesores (se llena en el Service si se requiere)
        );
    }

    public static Empresa mapToEmpresa(EmpresaDto empresaDto) {
        return new Empresa(
                empresaDto.getId(),
                empresaDto.getNombreEmpresa(),
                empresaDto.getRfc(),
                empresaDto.getDireccion(),
                empresaDto.getTelefono(),
                empresaDto.getCorreoContacto()
        );
    }
}