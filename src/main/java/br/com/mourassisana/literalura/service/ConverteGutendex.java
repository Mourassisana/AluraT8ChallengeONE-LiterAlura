package br.com.mourassisana.literalura.service;

import br.com.mourassisana.literalura.dto.AutorDTO;
import br.com.mourassisana.literalura.dto.LivroDTO;
import br.com.mourassisana.literalura.dto.DadosGutendexDTO;
import br.com.mourassisana.literalura.model.Autor;
import br.com.mourassisana.literalura.model.Idioma;
import br.com.mourassisana.literalura.model.Livro;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe utilitária para conversão de dados JSON em objetos Java.
 * Utiliza Jackson para deserialização e transformação em modelos internos.
 */
@Component
public class ConverteGutendex {

    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * Converte uma string JSON em um objeto da classe informada.
     *
     * @param json   JSON em formato de string
     * @param classe Classe do tipo de retorno desejado
     * @param <T>    Tipo genérico
     * @return Objeto convertido do tipo T
     */
    public <T> T obterDados(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);
        } catch (IOException e) {
            throw new RuntimeException("❌ Erro ao converter JSON para " + classe.getSimpleName(), e);
        }
    }

    /**
     * Converte o JSON da API Gutendex em um objeto Livro.
     * Utiliza apenas o primeiro resultado da busca.
     *
     * @param json JSON retornado pela API Gutendex
     * @return Objeto Livro com os dados extraídos
     */
    public Livro converte(String json) {
        DadosGutendexDTO resultado = obterDados(json, DadosGutendexDTO.class);
        List<LivroDTO> livrosEncontrados = resultado.getResults();

        if (livrosEncontrados == null || livrosEncontrados.isEmpty()) {
            return null;
        }

        LivroDTO livroDTO = livrosEncontrados.get(0);

        String titulo = livroDTO.getTitulo();
        Idioma idioma = Idioma.fromCodigo(livroDTO.getIdioma());
        List<Idioma> idiomas = idioma != null ? List.of(idioma) : List.of();
        List<Autor> autores = new ArrayList<>();

        for (AutorDTO autorDTO : livroDTO.getAuthors()) {
            Autor autor = new Autor(
                    autorDTO.getName(),
                    autorDTO.getBirthYear(),
                    autorDTO.getDeathYear()
            );
            autores.add(autor);
        }

        return new Livro(titulo, autores, idiomas, 0, "Gutendex");
    }
}
