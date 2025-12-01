package daw.es.apiresthoteles.repository;

import daw.es.apiresthoteles.entity.Categoria;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository extends CrudRepository<Categoria, Long> {

    Optional<Categoria> findByCodigo(String codigo);


}
