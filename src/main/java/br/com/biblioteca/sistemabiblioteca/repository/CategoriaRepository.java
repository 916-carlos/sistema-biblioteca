
package br.com.biblioteca.sistemabiblioteca.repository;

import br.com.biblioteca.sistemabiblioteca.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
