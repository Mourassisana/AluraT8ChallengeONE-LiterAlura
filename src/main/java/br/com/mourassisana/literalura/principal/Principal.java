package br.com.mourassisana.literalura.principal;

import br.com.mourassisana.literalura.controller.AutorController;
import br.com.mourassisana.literalura.controller.LivroController;
import br.com.mourassisana.literalura.model.Idioma;
import br.com.mourassisana.literalura.model.Livro;
import br.com.mourassisana.literalura.service.LivroService;
import br.com.mourassisana.literalura.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;

import java.util.Scanner;

/**
 * Classe principal responsável pela interação com o usuário.
 * Exibe o menu e delega ações para os controllers e serviços.
 */
@Component
public class Principal {

    private final Scanner scanner = new Scanner(System.in);
    private final LivroController livroController;
    private final AutorController autorController;
    private final LivroService livroService;
    private final QuoteService quoteService;

    @Autowired
    public Principal(LivroController livroController, AutorController autorController,
                     LivroService livroService, QuoteService quoteService) {
        this.livroController = livroController;
        this.autorController = autorController;
        this.livroService = livroService;
        this.quoteService = quoteService;
    }

    @Autowired
    private ApplicationContext context;

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n📖 Menu Literalura");
            System.out.println("1 - Buscar livro por título");
            System.out.println("2 - Listar livros cadastrados");
            System.out.println("3 - Listar autores cadastrados");
            System.out.println("4 - Listar autores vivos em determinado ano");
            System.out.println("5 - Listar livros por idioma");
            System.out.println("6 - Listar por nome do autor");
            System.out.println("7 - Top 10 livros LiterAlura");
            System.out.println("8 - LiterAlura Spells");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Entrada inválida. Por favor, digite um número.");
                continue;
            }

            switch (opcao) {
                case 1 -> buscarLivroPorTitulo();
                case 2 -> livroController.exibirLivrosCadastrados();
                case 3 -> autorController.exibirAutoresCadastrados();
                case 4 -> listarAutoresVivosPorAno();
                case 5 -> listarLivrosPorIdioma();
                case 6 -> buscarAutorPorNome();
                case 7 -> livroController.exibirTop10MaisBaixados();
                case 8 -> exibirQuoteAleatoria();
                case 0 -> {
                    System.out.println("👋 Encerrando aplicação...");
                    SpringApplication.exit(context, () -> 0);
                }
                default -> System.out.println("❌ Opção inválida. Tente novamente.");
            }
        }
    }

    private void buscarLivroPorTitulo() {
        System.out.print("🔍 Digite o título do livro: ");
        String titulo = scanner.nextLine();

        Livro livro = livroService.buscarLivroPorTitulo(titulo);

        if (livro != null) {
            livroController.cadastrarLivro(livro);
            System.out.println("✅ Livro cadastrado com sucesso!");
            exibirDadosDoLivro(livro);
        } else {
            System.out.println("📚 Nenhum resultado encontrado para esse título.");
        }
    }

    private void listarAutoresVivosPorAno() {
        System.out.print("📅 Digite o ano desejado: ");
        try {
            int ano = Integer.parseInt(scanner.nextLine());
            autorController.exibirAutoresVivosEm(ano);
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Ano inválido. Digite um número válido.");
        }
    }

    private void listarLivrosPorIdioma() {
        System.out.println("\n🌐 Idiomas disponíveis:");
        Idioma[] idiomas = Idioma.values();

        // Exibe os idiomas começando do número 1
        for (int i = 0; i < idiomas.length; i++) {
            System.out.println((i + 1) + " - " + idiomas[i].getNome());
        }

        System.out.print("Escolha o número do idioma: ");
        try {
            int escolha = Integer.parseInt(scanner.nextLine());
            int indiceReal = escolha - 1;

            if (indiceReal >= 0 && indiceReal < idiomas.length) {
                Idioma idiomaSelecionado = idiomas[indiceReal];
                livroController.exibirLivrosPorIdioma(idiomaSelecionado);
            } else {
                System.out.println("⚠️ Idioma não reconhecido. Escolha um número da lista.");
            }
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Entrada inválida. Digite um número.");
        }
    }

    private void buscarAutorPorNome() {
        System.out.print("🔍 Digite parte do nome do autor: ");
        String nome = scanner.nextLine();
        autorController.exibirAutoresPorNome(nome);
    }

    private void exibirQuoteAleatoria() {
        String quote = quoteService.getQuoteAleatoria();
        System.out.println("\n💬 LiterAlura Spells:");
        System.out.println("❝ " + quote + " ❞");
    }

    /**
     * Exibe os dados formatados de um livro no terminal.
     *
     * @param livro Livro a ser exibido
     */
    private void exibirDadosDoLivro(Livro livro) {
        System.out.println("\n📖 Informações do Livro:");
        System.out.println("----------------------------");

        System.out.println("📚 Título: " + livro.getTitulo());
        System.out.println("✍️ Autor: " + (livro.getAutor() != null ? livro.getAutor() : "Não informado"));
        System.out.println("🗣️ Idioma: " + (livro.getIdioma() != null ? livro.getIdioma().getNome() : "Não informado"));
        System.out.println("📄 Páginas: " + (livro.getNumeroPaginas() > 0 ? livro.getNumeroPaginas() : "Não informado"));
        System.out.println("📅 Publicação: " + (livro.getDataPublicacao() != null ? livro.getDataPublicacao() : "Não informada"));
        System.out.println("🔗 Fonte: " + (livro.getFonte() != null ? livro.getFonte() : "Não informada"));

        String downloads = (livro.getNumeroDownloads() == 0 && "Google Books".equals(livro.getFonte()))
                ? "Não informado pela fonte"
                : String.valueOf(livro.getNumeroDownloads());
        System.out.println("📥 Downloads: " + downloads);

        System.out.println("🏷️ Categoria: " + (livro.getCategoria() != null ? livro.getCategoria() : "Não informada"));
        System.out.println("⭐ Avaliação: " + (livro.getAvaliacao() > 0 ? livro.getAvaliacao() + "/5" : "Não avaliado"));

        System.out.println("----------------------------\n");
    }
}
