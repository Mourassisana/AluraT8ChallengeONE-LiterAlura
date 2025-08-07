package br.com.mourassisana.literalura.model;

import br.com.mourassisana.literalura.dto.AutorDTO;
import jakarta.persistence.*;

/**
 * Entidade que representa um autor de livro.
 * Contém nome, ano de nascimento e ano de falecimento.
 */
@Entity
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer anoNascimento;
    private Integer anoFalecimento;

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Autor() {}

    /**
     * Construtor completo para criação manual ou testes.
     *
     * @param nome Nome do autor
     * @param anoNascimento Ano de nascimento
     * @param anoFalecimento Ano de falecimento
     */
    public Autor(String nome, Integer anoNascimento, Integer anoFalecimento) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.anoFalecimento = anoFalecimento;
    }

    /**
     * Construtor que converte um {@link AutorDTO} em um {@link Autor}.
     *
     * @param dto Objeto DTO com os dados do autor
     */
    public Autor(AutorDTO dto) {
        this.nome = dto.getName();
        this.anoNascimento = dto.getBirthYear();
        this.anoFalecimento = dto.getDeathYear();
    }

    /**
     * Construtor simplificado usado para autores vindos do Google Books.
     *
     * @param nome Nome do autor
     */
    public Autor(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Integer getAnoNascimento() {
        return anoNascimento;
    }

    public Integer getAnoFalecimento() {
        return anoFalecimento;
    }

    @Override
    public String toString() {
        return nome + " (nascido em " + (anoNascimento != null ? anoNascimento : "?") + ")";
    }
}
