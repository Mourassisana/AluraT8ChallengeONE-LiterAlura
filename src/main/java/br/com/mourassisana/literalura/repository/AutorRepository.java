package br.com.mourassisana.literalura.repository;

import br.com.mourassisana.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositório responsável pelas operações de acesso a dados da entidade {@link Autor}.
 * Utiliza Spring Data JPA para facilitar consultas personalizadas e CRUD automático.
 */
@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {

    /**
     * Retorna todos os autores cadastrados no banco de dados.
     *
     * @return Lista completa de autores
     */
    @Query("SELECT a FROM Autor a")
    List<Autor> listarTodos();

    /**
     * Busca autores que estavam vivos em determinado ano.
     * Considera autores nascidos até o ano informado e que não tenham falecido
     * ou tenham falecido após esse ano.
     *
     * @param ano Ano de referência para verificar se o autor estava vivo
     * @return Lista de autores vivos no ano especificado
     */
    @Query("""
        SELECT a FROM Autor a
        WHERE a.anoNascimento <= :ano
        AND (a.anoFalecimento IS NULL OR a.anoFalecimento >= :ano)
    """)
    List<Autor> buscarAutoresVivosEm(int ano);

    /**
     * Busca autores cujo nome contenha o trecho informado.
     * A busca é feita de forma case-insensitive e utiliza o operador LIKE.
     *
     * Exemplo: buscarAutorPorNome("machado") pode retornar "Machado de Assis".
     *
     * @param nome Trecho do nome a ser buscado
     * @return Lista de autores cujo nome contenha o texto informado
     */
    @Query("""
        SELECT a FROM Autor a
        WHERE LOWER(a.nome) LIKE LOWER(CONCAT('%', :nome, '%'))
    """)
    List<Autor> buscarAutorPorNome(String nome);
}
