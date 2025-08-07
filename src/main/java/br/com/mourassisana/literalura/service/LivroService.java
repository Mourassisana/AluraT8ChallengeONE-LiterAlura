package br.com.mourassisana.literalura.service;

import br.com.mourassisana.literalura.dto.LivroDTO;
import br.com.mourassisana.literalura.model.Livro;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por buscar livros em APIs externas,
 * transformar os dados em objetos {@link Livro} e garantir
 * integridade básica das informações.
 *
 * A busca é realizada pelo título informado, usando Gutendex
 * como fonte primária e Google Books como fallback.
 */
@Service
public class LivroService {

    private final GutendexAPI gutendexAPI = new GutendexAPI();
    private final GoogleBooksAPI googleBooksAPI = new GoogleBooksAPI();

    /**
     * Busca um livro pelo título usando Gutendex e Google Books.
     * Se encontrado, converte para objeto {@link Livro}, normalizando campos críticos.
     * Retorna {@code null} se não encontrar resultados válidos.
     *
     * @param titulo título informado pelo usuário
     * @return Livro válido ou {@code null}
     */
    public Livro buscarLivroPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) return null;

        LivroDTO dto = gutendexAPI.buscarLivroPorTitulo(titulo);
        if (dto != null && validarTitulo(dto)) {
            dto.setFonte("Gutendex");
            normalizar(dto);
            return new Livro(dto);
        }

        LivroDTO googleDto = googleBooksAPI.buscarLivro(titulo);
        if (googleDto != null && validarTitulo(googleDto)) {
            googleDto.setFonte("Google Books");
            normalizar(googleDto);
            return new Livro(googleDto);
        }

        return null;
    }

    /**
     * Verifica se o DTO possui título válido.
     */
    private boolean validarTitulo(LivroDTO dto) {
        return dto.getTitulo() != null && !dto.getTitulo().trim().isEmpty();
    }

    /**
     * Normaliza campos sensíveis para garantir consistência no banco.
     */
    private void normalizar(LivroDTO dto) {
        dto.setTitulo(dto.getTitulo().trim());
        dto.setFonte(dto.getFonte().trim());
    }
}
