package br.com.mourassisana.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO que representa os dados essenciais de um livro.
 * Utilizado para transportar informações entre camadas e APIs externas.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LivroDTO {

    private String titulo;
    private String autor;
    private List<AutorDTO> authors;
    private String idioma;
    private String fonte;

    @JsonProperty("download_count")
    private Integer numeroDownloads;

    private String categoria;
    private Double avaliacao;

    @JsonProperty("publishedDate")
    private String dataPublicacao;

    @JsonProperty("pageCount")
    private Integer numeroPaginas;

    public LivroDTO(String titulo, String autor, List<AutorDTO> authors, String idioma, String fonte, Integer numeroDownloads) {
        this.titulo = titulo;
        this.autor = autor;
        this.authors = authors;
        this.idioma = idioma;
        this.fonte = fonte;
        this.numeroDownloads = numeroDownloads;
    }
}
