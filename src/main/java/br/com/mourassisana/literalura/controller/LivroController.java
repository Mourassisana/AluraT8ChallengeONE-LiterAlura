package br.com.mourassisana.literalura.controller;

import br.com.mourassisana.literalura.model.Idioma;
import br.com.mourassisana.literalura.model.Livro;
import br.com.mourassisana.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;

/**
 * Controller responsável pelas operações relacionadas à entidade {@link Livro}.
 * Atua como ponte entre a camada de apresentação e o repositório de livros.
 */
@RestController
public class LivroController {

    private final LivroRepository livroRepository;
    private final AutorController autorController;

    @Autowired
    public LivroController(LivroRepository livroRepository, AutorController autorController) {
        this.livroRepository = livroRepository;
        this.autorController = autorController;
    }

    /**
     * Cadastra um livro e seus respectivos autores.
     *
     * @param livro Livro a ser salvo
     */
    public void cadastrarLivro(Livro livro) {
        livroRepository.save(livro);
        livro.getAutores().forEach(autorController::cadastrarAutor);
    }

    /**
     * Exibe todos os livros cadastrados.
     */
    public void exibirLivrosCadastrados() {
        List<Livro> livros = livroRepository.listarTodos();

        if (livros.isEmpty()) {
            System.out.println("📭 Nenhum livro foi registrado em nossa estante digital.");
            return;
        }

        System.out.println("\n📚 Livros disponíveis no catálogo:");
        livros.forEach(System.out::println);
    }

    /**
     * Exibe os livros cadastrados em um idioma específico.
     *
     * @param idioma Idioma selecionado
     */
    public void exibirLivrosPorIdioma(Idioma idioma) {
        List<Livro> filtrados = livroRepository.buscarPorIdioma(idioma);

        if (filtrados.isEmpty()) {
            System.out.printf("📭 Nenhum livro encontrado no idioma: %s.%n", idioma.getNome());
            return;
        }

        System.out.printf("\n🌐 Livros disponíveis em %s:%n", idioma.getNome());
        filtrados.forEach(System.out::println);
    }

    /**
     * Exibe os 10 livros mais baixados com base no campo 'numeroDownloads'.
     */
    public void exibirTop10MaisBaixados() {
        List<Livro> livros = livroRepository.listarTodos();

        if (livros.isEmpty()) {
            System.out.println("📭 Ainda não há livros suficientes para gerar o ranking de popularidade.");
            return;
        }

        System.out.println("\n🏆 Os 10 livros mais populares entre nossos leitores:");
        livros.stream()
                .sorted(Comparator.comparingInt(
                        (Livro l) -> l.getNumeroDownloads() != null ? l.getNumeroDownloads() : 0
                ).reversed())
                .limit(10)
                .forEach(l -> System.out.printf("📥 %d downloads — \"%s\"%n", l.getNumeroDownloads(), l.getTitulo()));
    }

        // Delegações para AutorController
    public void exibirAutoresCadastrados() {
        autorController.exibirAutoresCadastrados();
    }

    public void exibirAutoresVivosEm(int ano) {
        autorController.exibirAutoresVivosEm(ano);
    }

    public void exibirAutoresPorNome(String nome) {
        autorController.exibirAutoresPorNome(nome);
    }
}