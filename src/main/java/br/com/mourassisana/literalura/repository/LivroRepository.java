package br.com.mourassisana.literalura.repository;

import br.com.mourassisana.literalura.model.Idioma;
import br.com.mourassisana.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositório responsável pelas operações de acesso a dados da entidade {@link Livro}.
 * Utiliza Spring Data JPA para facilitar consultas personalizadas e CRUD automático.
 */
@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

    /**
     * Retorna todos os livros cadastrados no banco.
     *
     * @return Lista completa de livros
     */
    @Query("SELECT l FROM Livro l")
    List<Livro> listarTodos();

    /**
     * Busca livros filtrando pelo idioma.
     * Realiza junção com a coleção de idiomas da entidade.
     *
     * @param idioma Idioma desejado
     * @return Lista de livros no idioma informado
     */
    @Query("""
        SELECT l FROM Livro l
        JOIN l.idiomas i
        WHERE i = :idioma
    """)
    List<Livro> buscarPorIdioma(Idioma idioma);

    /**
     * Retorna os 10 livros com maior número de downloads.
     * Ordena em ordem decrescente pelo campo 'numeroDownloads'.
     * Ideal para gerar estatísticas de popularidade.
     *
     * @return Lista dos 10 livros mais baixados
     */
    @Query("""
        SELECT l FROM Livro l
        ORDER BY l.numeroDownloads DESC
    """)
    List<Livro> top10MaisBaixados();
}
