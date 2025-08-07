package br.com.mourassisana.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * DTO que encapsula o resultado da busca na API Gutendex.
 * Contém metadados da busca e a lista de livros encontrados.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DadosGutendexDTO {

    private int count;
    private String next;
    private String previous;
    private List<LivroDTO> results;

    public int getCount() {
        return count;
    }

    public String getNext() {
        return next;
    }

    public String getPrevious() {
        return previous;
    }

    public List<LivroDTO> getResults() {
        return results;
    }
}
