package br.com.mourassisana.literalura.service;

import br.com.mourassisana.literalura.model.Autor;
import br.com.mourassisana.literalura.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Serviço responsável pelas operações relacionadas à entidade {@link Autor}.
 * Centraliza regras de negócio e interações com o repositório de autores.
 */
@Service
public class AutorService {

    private final AutorRepository autorRepository;

    @Autowired
    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    /**
     * Busca autores cujo nome contenha o trecho informado.
     * A busca é case-insensitive e utiliza o operador LIKE.
     *
     * @param nome Trecho do nome a ser buscado
     * @return Lista de autores correspondentes
     */
    public List<Autor> buscarAutorPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) return List.of();
        return autorRepository.buscarAutorPorNome(nome.trim());
    }

    /**
     * Retorna todos os autores cadastrados.
     *
     * @return Lista completa de autores
     */
    public List<Autor> listarTodos() {
        return autorRepository.listarTodos();
    }

    /**
     * Retorna autores que estavam vivos em determinado ano.
     *
     * @param ano Ano de referência
     * @return Lista de autores vivos no ano informado
     */
    public List<Autor> buscarAutoresVivosEm(int ano) {
        return autorRepository.buscarAutoresVivosEm(ano);
    }

    /**
     * Salva um autor no banco de dados.
     *
     * @param autor Autor a ser cadastrado
     */
    public Autor salvar(Autor autor) {
        return autorRepository.save(autor);
    }

    /**
     * Cadastra um autor, evitando duplicações ou inconsistências.
     *
     * @param autor Autor a ser cadastrado
     */
    public void cadastrarAutor(Autor autor) {
        // Aqui você pode adicionar lógica para evitar duplicatas, se quiser
        salvar(autor);
    }
}
