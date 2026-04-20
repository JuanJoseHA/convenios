package itch.tpw.convenios.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import itch.tpw.convenios.modelo.Convenio;

public interface ConvenioRepositorio extends JpaRepository<Convenio, Long> {
	
	List<Convenio> findByEmpresa_Id(Long id);
	
}

