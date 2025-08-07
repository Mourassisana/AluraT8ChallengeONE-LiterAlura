package br.com.mourassisana.literalura.controller;

import br.com.mourassisana.literalura.model.Autor;
import br.com.mourassisana.literalura.service.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST responsável por operações relacionadas à entidade Autor.
 */
@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;

    @Autowired
    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @PostMapping
    public Autor cadastrarAutor(@RequestBody Autor autor) {
        return autorService.salvar(autor);
    }

    @GetMapping
    public List<Autor> listarAutores() {
        return autorService.listarTodos();
    }

    @GetMapping("/vivos")
    public List<Autor> listarAutoresVivos(@RequestParam int ano) {
        return autorService.buscarAutoresVivosEm(ano);
    }

    @GetMapping("/buscar")
    public List<Autor> buscarAutorPorNome(@RequestParam String nome) {
        return autorService.buscarAutorPorNome(nome);
    }

    public void exibirAutoresCadastrados() {
        List<Autor> autores = autorService.listarTodos();

        if (autores.isEmpty()) {
            System.out.println("📭 Nenhum autor cadastrado.");
            return;
        }

        System.out.println("\n👤 Autores registrados:");
        autores.forEach(System.out::println);
    }

    public void exibirAutoresVivosEm(int ano) {
        List<Autor> vivos = autorService.buscarAutoresVivosEm(ano);

        if (vivos.isEmpty()) {
            System.out.printf("📭 Nenhum autor cadastrado foi encontrado no ano %d.%n", ano);
            return;
        }

        System.out.printf("\n📅 Autores cadastrados vivos em %d:%n", ano);
        vivos.forEach(System.out::println);
    }

    public void exibirAutoresPorNome(String nome) {
        List<Autor> encontrados = autorService.buscarAutorPorNome(nome);

        if (encontrados.isEmpty()) {
            System.out.printf("📭 Nenhum autor encontrado com o nome \"%s\".%n", nome);
            return;
        }

        System.out.printf("\n🔍 Autores encontrados com \"%s\":%n", nome);
        encontrados.forEach(System.out::println);
    }

}
