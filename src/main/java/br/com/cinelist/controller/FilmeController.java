package br.com.cinelist.controller;
 
import java.util.Optional;
 
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.cinelist.model.Filme;
import br.com.cinelist.repository.FilmeRepository;
import jakarta.validation.Valid;
 
// >>> @Controller identifica a classe que controla as requisições e retorna páginas <<<
@Controller
@RequestMapping("/filmes")
public class FilmeController {
 
    private final FilmeRepository repo;
 
    // >>> Construtor FilmeController que vai atualizando o nosso banco de dados <<<
    public FilmeController(FilmeRepository repo) {
        this.repo = repo;
    }
 
    // READ: lista todos os filmes.
    @GetMapping
    public String listar(Model model) {
        // >>> addAttribute vincula os campos do formulario a um projeto java <<<
        model.addAttribute("filmes", repo.findAll(Sort.by("titulo")));
        return "lista";
    }
 
    // CREATE: abre o formulário de cadastro.
    @GetMapping("/novo")
    public String novo(Model model) {
        // >>> pra preencher ele <<<
        model.addAttribute("filme", new Filme());
        return "formulario";
    }
 
    // CREATE e UPDATE: recebe o formulário e salva o filme.
    @PostMapping("/salvar")
    public String salvar(
            @Valid @ModelAttribute("filme") Filme filme,
            BindingResult resultado) {
 
        // >>> se teve um erro salvando, ele retorna para pagina formulario <<<
        if (resultado.hasErrors()) {
            return "formulario";
        }
 
        repo.save(filme);
        return "redirect:/filmes";
    }
 
    // UPDATE: busca o filme que será editado.
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
 
        // >>>pega o Id do banco de dados do filme controller, se o filme noa existir, ele retorna para o formulario <<<
        Optional<Filme> filme = repo.findById(id);
 
        // Se o ID não existir, volta para a listagem.
        if (filme.isEmpty()) {
            return "redirect:/filmes";
        }
        model.addAttribute("filme", filme.get());
        return "formulario";
    }
 
    // DELETE: exclui o filme pelo ID.
    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        // >>> o metodo post ele aplica os dados no formulario, e redirect:/filmes leva de volta pra pagina inicial <<<
        repo.deleteById(id);
        return "redirect:/filmes";
    }
}
