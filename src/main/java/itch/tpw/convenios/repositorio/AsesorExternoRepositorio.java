package itch.tpw.convenios.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import itch.tpw.convenios.modelo.AsesorExterno;

public interface AsesorExternoRepositorio extends JpaRepository<AsesorExterno, Long> {

	List<AsesorExterno> findByEmpresa_Id(Long id);

	AsesorExterno findByAlumnoId(Long alumnoId);

}

