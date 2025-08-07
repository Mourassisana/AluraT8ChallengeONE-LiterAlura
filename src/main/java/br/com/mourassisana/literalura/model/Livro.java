package br.com.mourassisana.literalura.model;

import br.com.mourassisana.literalura.dto.LivroDTO;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa um livro cadastrado na aplicação.
 * Contém título, autores, idiomas, número de downloads, fonte de origem e status de favorito.
 */
@Entity
@Getter
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String fonte;

    @Column(nullable = false)
    private Integer numeroDownloads; // ✅ Alterado de int para Integer

    @Column
    private String categoria;

    @Column
    private Double avaliacao; // ✅ Já estava ajustado

    @Column
    private Integer numeroPaginas; // ✅ Alterado de int para Integer

    @Column
    private String dataPublicacao;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
            name = "livro_autor",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<Autor> autores = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER, targetClass = Idioma.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "livro_idiomas", joinColumns = @JoinColumn(name = "livro_id"))
    @Column(name = "idioma")
    private List<Idioma> idiomas = new ArrayList<>();

    @Column(nullable = false)
    private Boolean favorito = false; // ✅ Já estava como wrapper

    public Livro() {}

    public Livro(String titulo, List<Autor> autores, List<Idioma> idiomas, Integer numeroDownloads, String fonte) {
        this.titulo = titulo;
        this.autores = autores != null ? autores : new ArrayList<>();
        this.idiomas = idiomas != null ? idiomas : new ArrayList<>();
        this.numeroDownloads = numeroDownloads != null ? numeroDownloads : 0;
        this.fonte = fonte;
        this.favorito = false;
    }

    public Livro(LivroDTO dto) {
        this.titulo = dto.getTitulo();
        this.fonte = dto.getFonte();
        this.numeroDownloads = dto.getNumeroDownloads();
        this.favorito = false;
        this.categoria = dto.getCategoria();
        this.avaliacao = dto.getAvaliacao();
        this.numeroPaginas = dto.getNumeroPaginas();
        this.dataPublicacao = dto.getDataPublicacao();

        if (dto.getAuthors().isEmpty()) {
            this.autores = List.of(new Autor(dto.getAutor()));
        } else {
            this.autores = dto.getAuthors().stream()
                    .map(Autor::new)
                    .toList();
        }

        this.idiomas = new ArrayList<>();
    }

    public String getAutor() {
        return !autores.isEmpty() ? autores.get(0).getNome() : null;
    }

    public Idioma getIdioma() {
        return !idiomas.isEmpty() ? idiomas.get(0) : null;
    }

    @Override
    public String toString() {
        String autoresStr = autores != null && !autores.isEmpty()
                ? autores.toString()
                : "(sem autores)";

        String idiomasStr = idiomas != null && !idiomas.isEmpty()
                ? idiomas.toString()
                : "(sem idiomas)";

        return "\n📖 Título: " + (titulo != null && !titulo.isEmpty() ? titulo : "(título não encontrado)") +
                "\n✍️ Autor(es): " + (!autoresStr.isEmpty() ? autoresStr : "(autor não encontrado)") +
                "\n🌐 Idioma(s): " + (!idiomasStr.isEmpty() ? idiomasStr : "(idioma não informado)") +
                "\n📥 Downloads: " + (numeroDownloads != null ? numeroDownloads : "(dados não disponíveis)") +
                "\n🔎 Fonte: " + (fonte != null && !fonte.isEmpty() ? fonte : "(sem fonte)");
    }
}
