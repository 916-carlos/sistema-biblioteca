
package br.com.biblioteca.sistemabiblioteca.controller;

import br.com.biblioteca.sistemabiblioteca.model.Livro;
import br.com.biblioteca.sistemabiblioteca.repository.LivroRepository;
import br.com.biblioteca.sistemabiblioteca.repository.AutorRepository;
import br.com.biblioteca.sistemabiblioteca.repository.CategoriaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LivroController {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public LivroController(
            LivroRepository livroRepository,
            AutorRepository autorRepository,
            CategoriaRepository categoriaRepository) {

        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.categoriaRepository = categoriaRepository;
    }

    // Listar livros
    @GetMapping("/livros")
    public String listar(Model model) {
        model.addAttribute("livros", livroRepository.findAll());
        return "livros";
    }

    // Abrir formulário de cadastro
    @GetMapping("/livros/novo")
    public String novo(Model model) {
        model.addAttribute("livro", new Livro());
        model.addAttribute("autores", autorRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());

        return "formulario-livro";
    }

    // Abrir formulário de edição
    @GetMapping("/livros/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        model.addAttribute("livro", livro);
        model.addAttribute("autores", autorRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());

        return "formulario-livro";
    }

    // Salvar livro (novo ou editado)
    @PostMapping("/livros/salvar")
    public String salvar(@ModelAttribute Livro livro) {
        livroRepository.save(livro);
        return "redirect:/livros";
    }

    // Excluir livro
    @GetMapping("/livros/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        livroRepository.deleteById(id);
        return "redirect:/livros";
    }
}
