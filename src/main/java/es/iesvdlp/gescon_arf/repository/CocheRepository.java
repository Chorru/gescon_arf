package es.iesvdlp.gescon_arf.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import es.iesvdlp.gescon_arf.model.Coche;

public interface CocheRepository extends JpaRepository<Coche, Integer> {

    List<Coche> findByMarca(String marca);

}