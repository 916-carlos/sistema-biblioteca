
package br.com.biblioteca.sistemabiblioteca.repository;

import br.com.biblioteca.sistemabiblioteca.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {

}
