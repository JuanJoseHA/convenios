package itch.tpw.convenios.repositorio                               ;

import org.springframework.data.jpa.repository.JpaRepository;

import itch.tpw.convenios.modelo.Empresa;

public interface EmpresaRepositorio extends JpaRepository<Empresa, Long> {
}