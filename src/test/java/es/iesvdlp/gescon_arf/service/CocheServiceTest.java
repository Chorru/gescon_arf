package es.iesvdlp.gescon_arf.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import es.iesvdlp.gescon_arf.model.Coche;
import es.iesvdlp.gescon_arf.repository.CocheRepository;

public class CocheServiceTest {

    @Test
    void consultarCochesPorMarcaSeatDevuelveTresCoches() {
        CocheRepository cocheRepository = mock(CocheRepository.class);
        CocheService cocheService = new CocheService(cocheRepository);

        List<Coche> cochesSeat = List.of(
                new Coche(2, "Seat", "Leon", 1600),
                new Coche(4, "Seat", "Clio", 1400),
                new Coche(5, "Seat", "Ibiza", 1400)
        );

        when(cocheRepository.findByMarca("Seat")).thenReturn(cochesSeat);

        List<Coche> resultado = cocheService.consultarCochesPorMarca("Seat");

        assertEquals(3, resultado.size());
        verify(cocheRepository).findByMarca("Seat");
    }

    @Test
    void consultarCochesPorMarcaInexistenteDevuelveListaVacia() {
        CocheRepository cocheRepository = mock(CocheRepository.class);
        CocheService cocheService = new CocheService(cocheRepository);

        when(cocheRepository.findByMarca("Ferrari")).thenReturn(List.of());

        List<Coche> resultado = cocheService.consultarCochesPorMarca("Ferrari");

        assertTrue(resultado.isEmpty());
    }

    @Test
    void crearNuevoCocheConCilindradaNulaLanzaError() {
        CocheRepository cocheRepository = mock(CocheRepository.class);
        CocheService cocheService = new CocheService(cocheRepository);

        Coche coche = new Coche(8, "Volkswagen", "Golf", null);

        assertThrows(IllegalArgumentException.class, () -> {
            cocheService.crearNuevoCoche(coche);
        });

        verify(cocheRepository, never()).save(any());
    }

    @Test
    void crearNuevoCocheConCilindradaCeroLanzaError() {
        CocheRepository cocheRepository = mock(CocheRepository.class);
        CocheService cocheService = new CocheService(cocheRepository);

        Coche coche = new Coche(8, "Volkswagen", "Golf", 0);

        assertThrows(IllegalArgumentException.class, () -> {
            cocheService.crearNuevoCoche(coche);
        });

        verify(cocheRepository, never()).save(any());
    }

    @Test
    void crearNuevoCocheConDatosValidosGuardaCorrectamente() {
        CocheRepository cocheRepository = mock(CocheRepository.class);
        CocheService cocheService = new CocheService(cocheRepository);

        Coche coche = new Coche(8, "Volkswagen", "Golf", 2000);

        when(cocheRepository.save(coche)).thenReturn(coche);

        Coche resultado = cocheService.crearNuevoCoche(coche);

        assertEquals("Volkswagen", resultado.getMarca());
        assertEquals("Golf", resultado.getModelo());
        assertEquals(2000, resultado.getCilindrada());
        verify(cocheRepository).save(coche);
    }
}