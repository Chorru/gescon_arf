package es.iesvdlp.gescon_arf.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import es.iesvdlp.gescon_arf.model.Coche;
import es.iesvdlp.gescon_arf.repository.CocheRepository;

@Service
public class CocheService {

    private final CocheRepository cocheRepository;

    public CocheService(CocheRepository cocheRepository) {
        this.cocheRepository = cocheRepository;
    }

    public List<Coche> consultarCochesPorMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            return Collections.emptyList();
        }

        return cocheRepository.findByMarca(marca);
    }

    public Coche crearNuevoCoche(Coche coche) {
        if (coche == null) {
            throw new IllegalArgumentException("El coche no puede ser nulo");
        }

        if (coche.getMarca() == null || coche.getMarca().trim().isEmpty()) {
            throw new IllegalArgumentException("La marca es obligatoria");
        }

        if (coche.getModelo() == null || coche.getModelo().trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo es obligatorio");
        }

        if (coche.getCilindrada() == null || coche.getCilindrada() <= 0) {
            throw new IllegalArgumentException("La cilindrada debe ser mayor que 0");
        }

        return cocheRepository.save(coche);
    }
}