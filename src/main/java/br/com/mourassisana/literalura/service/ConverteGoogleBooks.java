package br.com.mourassisana.literalura.service;

import br.com.mourassisana.literalura.dto.LivroDTO;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;

/**
 * Classe responsável por converter os dados da API Google Books
 * em objetos do tipo {@link LivroDTO}.
 *
 * Utiliza apenas o primeiro autor e ignora dados não disponíveis.
 */
public class ConverteGoogleBooks {

    /**
     * Converte um {@link JsonNode} da resposta da Google Books em um {@link LivroDTO}.
     * Este método assume que o nó representa um único item da lista "items".
     *
     * @param item Nó JSON representando um livro individual
     * @return Objeto {@link LivroDTO} com os dados extraídos
     */
    public LivroDTO converter(JsonNode item) {
        JsonNode volumeInfo = item.path("volumeInfo");

        String titulo = volumeInfo.path("title").asText("");
        String autor = volumeInfo.path("authors").isArray() && volumeInfo.path("authors").size() > 0
                ? volumeInfo.path("authors").get(0).asText("")
                : "";
        String idioma = volumeInfo.path("language").asText("");
        String categoria = volumeInfo.path("categories").isArray() && volumeInfo.path("categories").size() > 0
                ? volumeInfo.path("categories").get(0).asText("")
                : "";
        Double avaliacao = volumeInfo.has("averageRating")
                ? volumeInfo.path("averageRating").asDouble(0.0)
                : 0.0;
        String dataPublicacao = volumeInfo.path("publishedDate").asText("");
        int numeroPaginas = volumeInfo.path("pageCount").asInt(0);

        return new LivroDTO(
                titulo,
                autor,
                Collections.emptyList(),
                idioma,
                "Google Books",
                0,
                categoria,
                avaliacao,
                dataPublicacao,
                numeroPaginas
        );
    }
}
