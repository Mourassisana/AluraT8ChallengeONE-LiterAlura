package br.com.mourassisana.literalura.service;

import br.com.mourassisana.literalura.dto.LivroDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Serviço responsável por consumir a API pública Gutendex.
 * Realiza requisições HTTP e retorna os dados em formato DTO.
 */
@Service
public class GutendexAPI {

    private static final String URL_BASE = "https://gutendex.com/books/?search=";
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * Realiza uma requisição GET para o endereço informado.
     *
     * @param url URL da API Gutendex com parâmetros de busca
     * @return String contendo o corpo da resposta em JSON
     */
    private String buscarDados(String url) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return response.body();
        } catch (IOException | InterruptedException e) {
            System.out.println("❌ Erro ao consumir a API Gutendex: " + e.getMessage());
            return null;
        }
    }

    /**
     * Busca um livro pelo título e retorna o primeiro resultado como LivroDTO.
     *
     * @param titulo título do livro
     * @return LivroDTO ou {@code null} se não houver resultados
     */
    public LivroDTO buscarLivroPorTitulo(String titulo) {
        String url = URL_BASE + titulo.replace(" ", "+");
        String json = buscarDados(url);

        if (json == null || json.isBlank()) {
            return null;
        }

        try {
            JsonNode root = mapper.readTree(json);
            JsonNode resultados = root.path("results");

            if (!resultados.isArray() || resultados.isEmpty()) {
                return null;
            }

            LivroDTO dto = mapper.treeToValue(resultados.get(0), LivroDTO.class);
            dto.setFonte("Gutendex");
            return dto;

        } catch (IOException e) {
            System.out.println("❌ Erro ao processar JSON da Gutendex: " + e.getMessage());
            return null;
        }
    }
}
