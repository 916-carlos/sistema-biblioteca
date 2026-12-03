
package br.com.biblioteca.sistemabiblioteca.controller;

import br.com.biblioteca.sistemabiblioteca.model.Autor;
import br.com.biblioteca.sistemabiblioteca.repository.AutorRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AutorController {

    private final AutorRepository autorRepository;

    public AutorController(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    // Listar autores
    @GetMapping("/autores")
    public String listar(Model model) {
        model.addAttribute("autores", autorRepository.findAll());
        return "autores";
    }

    // Abrir formulário de cadastro
    @GetMapping("/autores/novo")
    public String novo(Model model) {
        model.addAttribute("autor", new Autor());
        return "formulario-autor";
    }

    // Salvar autor
    @PostMapping("/autores/salvar")
    public String salvar(@ModelAttribute Autor autor) {
        autorRepository.save(autor);
        return "redirect:/autores";
    }

    // Excluir autor
    @GetMapping("/autores/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        autorRepository.deleteById(id);
        return "redirect:/autores";
    }

    // Abrir formulário de edição
    @GetMapping("/autores/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Autor autor = autorRepository.findById(id).orElseThrow();

        model.addAttribute("autor", autor);

        return "formulario-autor";
    }
}
