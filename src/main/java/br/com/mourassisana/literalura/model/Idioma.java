package br.com.mourassisana.literalura.model;

import java.util.*;

/**
 * Enum que representa os idiomas disponíveis na aplicação.
 * Cada idioma possui um nome amigável e uma lista de códigos ISO que o representam.
 */
public enum Idioma {

    EN("Inglês", List.of("en", "en-us", "en-gb")),
    PT("Português", List.of("pt", "pt-br", "pt-pt")),
    FR("Francês", List.of("fr", "fr-fr")),
    ES("Espanhol", List.of("es", "es-es")),
    DE("Alemão", List.of("de", "de-de"));

    private final String nome;
    private final List<String> codigos;

    /**
     * Construtor do enum.
     *
     * @param nome Nome amigável do idioma
     * @param codigos Lista de códigos ISO que representam o idioma
     */
    Idioma(String nome, List<String> codigos) {
        this.nome = nome;
        this.codigos = codigos;
    }

    /**
     * Retorna o nome amigável do idioma.
     *
     * @return Nome do idioma
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna os códigos ISO associados ao idioma.
     *
     * @return Lista de códigos ISO
     */
    public List<String> getCodigos() {
        return codigos;
    }

    /**
     * Converte um código ISO (como "pt-br", "en-us") em um {@link Idioma}.
     * A busca é feita ignorando maiúsculas/minúsculas.
     *
     * @param codigo Código do idioma
     * @return Idioma correspondente ou {@code null} se não reconhecido
     */
    public static Idioma fromCodigo(String codigo) {
        if (codigo == null) return null;
        String normalizado = codigo.toLowerCase();

        for (Idioma idioma : values()) {
            if (idioma.codigos.contains(normalizado)) {
                return idioma;
            }
        }

        System.out.println("⚠️ Idioma não reconhecido: \"" + codigo + "\". Será ignorado.");
        return null;
    }
}
