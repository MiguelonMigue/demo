package Controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.awt.print.Pageable;

@RestController
@RequestMapping("/entradas")
public class EntradaController {
    @Autowired
    private EntradaRepository repository;


    @Transactional
    @PostMapping
    public void registrar(@RequestBody @Valid DatosRegistroEntrada  datos){
        repository.save(new Entrada(datos));
    }

    @GetMapping
    public Page<DatosListaEntrada>detallar (@PageableDefault(size=10, sort={"customer_id"})
                                            Pageable paginacion ){
        return repository.findAll(paginacion).map(DatosListaEntrada::new);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosListaEntrada>detallar (@PathVariable Long id){
        var entrada = repository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Entrada no encontrada"));
        DatosListaEntrada datos = new DatosListaEntrada(entrada);
        return ResponseEntity.ok(datos);
    }

    @PutMapping
    public void actualizar(@RequestBody @Valid DatosActualizacionEntrada datos){
        var entrada = repository.getReferenceById(datos.id());
        entrada.actualizarInformacion(datos);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        repository.deleteById(id);
    }
}
