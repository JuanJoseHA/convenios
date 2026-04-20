package itch.tpw.convenios.controlador;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import itch.tpw.convenios.dto.AsesorExternoDto;
import itch.tpw.convenios.servicio.AsesorExternoServicio;
import lombok.AllArgsConstructor;

@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping("/api/asesores")
public class AsesorExternoControlador {

    private AsesorExternoServicio asesorServicio;

    @PostMapping
    public ResponseEntity<AsesorExternoDto> createAsesorExterno(@RequestBody AsesorExternoDto asesorDto) {
        AsesorExternoDto savedAsesor = asesorServicio.createAsesorExterno(asesorDto);
        return new ResponseEntity<>(savedAsesor, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AsesorExternoDto> getAsesorExternoById(@PathVariable("id") Long id) {
        AsesorExternoDto asesorDto = asesorServicio.getAsesorExternoById(id);
        return ResponseEntity.ok(asesorDto);
    }

    @GetMapping
    public ResponseEntity<List<AsesorExternoDto>> getAllAsesoresExternos() {
        List<AsesorExternoDto> asesores = asesorServicio.getAllAsesoresExternos();
        return ResponseEntity.ok(asesores);
    }

    @GetMapping("/alumno/{alumnoId}")
    public ResponseEntity<String> getAsesoresByAlumnoId(@PathVariable("alumnoId") Long alumnoId) {
        AsesorExternoDto asesor = asesorServicio.getAsesoresByAlumnoId(alumnoId);
        return ResponseEntity.ok(asesor.getNombre());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AsesorExternoDto> updateAsesorExterno(@PathVariable("id") Long id,
                                                                @RequestBody AsesorExternoDto updateAsesor) {
        AsesorExternoDto asesorDto = asesorServicio.updateAsesorExterno(id, updateAsesor);
        return ResponseEntity.ok(asesorDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAsesorExterno(@PathVariable("id") Long id) {
        asesorServicio.deleteAsesorExterno(id);
        return ResponseEntity.ok("Asesor Externo eliminado correctamente");
    }
}