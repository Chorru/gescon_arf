package es.iesvdlp.gescon_arf.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import es.iesvdlp.gescon_arf.model.Coche;
import es.iesvdlp.gescon_arf.service.CocheService;

@RestController
@RequestMapping("/coches")
public class CocheController {

    private final CocheService cocheService;

    public CocheController(CocheService cocheService) {
        this.cocheService = cocheService;
    }

    @GetMapping
    public List<Coche> consultarCochesPorMarca(@RequestParam(required = false) String marca) {
        return cocheService.consultarCochesPorMarca(marca);
    }

    @PostMapping
    public ResponseEntity<?> crearNuevoCoche(@RequestBody Coche coche) {
        try {
            Coche cocheCreado = cocheService.crearNuevoCoche(coche);
            return ResponseEntity.status(HttpStatus.CREATED).body(cocheCreado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
