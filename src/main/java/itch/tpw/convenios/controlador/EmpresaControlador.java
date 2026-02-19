package itch.tpw.convenios.controlador;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import itch.tpw.convenios.dto.EmpresaDto;
import itch.tpw.convenios.servicio.EmpresaServicio;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/empresas")
public class EmpresaControlador {

    private EmpresaServicio empresaServicio;

    @PostMapping
    public ResponseEntity<EmpresaDto> createEmpresa(@RequestBody EmpresaDto empresaDto) {
        EmpresaDto savedEmpresa = empresaServicio.createEmpresa(empresaDto);
        return new ResponseEntity<>(savedEmpresa, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<EmpresaDto> getEmpresaById(@PathVariable("id") Long id) {
        EmpresaDto empresaDto = empresaServicio.getEmpresaById(id);
        return ResponseEntity.ok(empresaDto);
    }

    @GetMapping("/{id}/convenios")
    public ResponseEntity<EmpresaDto> getEmpresaConConvenios(@PathVariable("id") Long id) {
        EmpresaDto empresaDto = empresaServicio.getEmpresaConConvenios(id);
        return ResponseEntity.ok(empresaDto);
    }

    @GetMapping("/{id}/asesores")
    public ResponseEntity<EmpresaDto> getEmpresaConAsesores(@PathVariable("id") Long id) {
        EmpresaDto empresaDto = empresaServicio.getEmpresaConAsesores(id);
        return ResponseEntity.ok(empresaDto);
    }

    @GetMapping
    public ResponseEntity<List<EmpresaDto>> getAllEmpresas() {
        List<EmpresaDto> empresas = empresaServicio.getAllEmpresas();
        return ResponseEntity.ok(empresas);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpresaDto> updateEmpresa(@PathVariable("id") Long id, 
                                                    @RequestBody EmpresaDto updateEmpresa) {
        EmpresaDto empresaDto = empresaServicio.updateEmpresa(id, updateEmpresa);
        return ResponseEntity.ok(empresaDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmpresa(@PathVariable("id") Long id) {
        empresaServicio.deleteEmpresa(id);
        return ResponseEntity.ok("Empresa eliminada correctamente");
    }
}