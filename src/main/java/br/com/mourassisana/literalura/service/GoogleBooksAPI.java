package br.com.mourassisana.literalura.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import br.com.mourassisana.literalura.dto.LivroDTO;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Classe responsável por consumir a API Google Books e retornar dados de livros.
 * Utiliza apenas o primeiro resultado da busca.
 */
public class GoogleBooksAPI {

    private static final String URL_BASE = "https://www.googleapis.com/books/v1/volumes?q=intitle:";
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();
    private final ConverteGoogleBooks conversor = new ConverteGoogleBooks();

    /**
     * Busca um livro pelo título na API Google Books.
     * Retorna apenas o primeiro resultado encontrado.
     *
     * @param titulo Título do livro a ser buscado
     * @return Objeto {@link LivroDTO} com os dados do livro, ou {@code null} se não encontrado
     */
    public LivroDTO buscarLivro(String titulo) {
        String url = URL_BASE + titulo.replace(" ", "+");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonNode root = mapper.readTree(response.body());
            JsonNode items = root.path("items");

            if (items.isArray() && items.size() > 0) {
                JsonNode primeiroItem = items.get(0);
                return conversor.converter(primeiroItem);
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("❌ Erro ao buscar livro no Google Books: " + e.getMessage());
        }

        return null;
    }
}
