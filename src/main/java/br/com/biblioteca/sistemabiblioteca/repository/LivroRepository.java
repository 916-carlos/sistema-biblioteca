
package br.com.biblioteca.sistemabiblioteca.repository;

import br.com.biblioteca.sistemabiblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {

}
