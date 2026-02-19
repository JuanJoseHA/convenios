package itch.tpw.convenios.controlador;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import itch.tpw.convenios.dto.ConvenioDto;
import itch.tpw.convenios.servicio.ConvenioServicio;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/convenios")
public class ConvenioControlador {

    private ConvenioServicio convenioServicio;

    @PostMapping
    public ResponseEntity<ConvenioDto> createConvenio(@RequestBody ConvenioDto convenioDto) {
        ConvenioDto savedConvenio = convenioServicio.createConvenio(convenioDto);
        return new ResponseEntity<>(savedConvenio, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConvenioDto> getConvenioById(@PathVariable("id") Long id) {
        ConvenioDto convenioDto = convenioServicio.getConvenioById(id);
        return ResponseEntity.ok(convenioDto);
    }

    @GetMapping("/{id}/asesores")
    public ResponseEntity<ConvenioDto> getConvenioConAsesores(@PathVariable("id") Long id) {
        ConvenioDto convenioDto = convenioServicio.getConvenioConAsesores(id);
        return ResponseEntity.ok(convenioDto);
    }

    @GetMapping
    public ResponseEntity<List<ConvenioDto>> getAllConvenios() {
        List<ConvenioDto> convenios = convenioServicio.getAllConvenios();
        return ResponseEntity.ok(convenios);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConvenioDto> updateConvenio(@PathVariable("id") Long id,
                                                      @RequestBody ConvenioDto updateConvenio) {
        ConvenioDto convenioDto = convenioServicio.updateConvenio(id, updateConvenio);
        return ResponseEntity.ok(convenioDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteConvenio(@PathVariable("id") Long id) {
        convenioServicio.deleteConvenio(id);
        return ResponseEntity.ok("Convenio eliminado correctamente");
    }
}