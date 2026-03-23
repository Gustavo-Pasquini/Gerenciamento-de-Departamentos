package unicesumar.gerenciamento_de_departamentos.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import unicesumar.gerenciamento_de_departamentos.Models.DepartamentoModel;
import unicesumar.gerenciamento_de_departamentos.Services.DepartamentoService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(path="/departamentos")
public class DepartamentoController {

    @Autowired
    private DepartamentoService departamentoService;

    @PostMapping
    public ResponseEntity<DepartamentoModel> criarDepartamento(@RequestBody DepartamentoModel departamentoModel) {
        DepartamentoModel request = departamentoService.criarDepartamento(departamentoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/departamentos/{id}").buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<DepartamentoModel>> listarDepartamentos() {
        List<DepartamentoModel> resquest = departamentoService.listarDepartamentos();
        return ResponseEntity.ok().body(resquest);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<DepartamentoModel> listarDepartamentoPorId(@PathVariable Long id) {
        DepartamentoModel request = departamentoService.listarDepartamentoPorId(id);
        return ResponseEntity.ok().body(request);
    }

    @DeleteMapping(path="/{id}")
    public ResponseEntity<Void> deletarDepartamentoPorId(@PathVariable Long id) {
        departamentoService.deletarDepartamentoPorId(id);
        return ResponseEntity.noContent().build();
    }
}
