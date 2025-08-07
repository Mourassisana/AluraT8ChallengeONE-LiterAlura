package br.com.mourassisana.literalura.service;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Serviço responsável por fornecer frases inspiradoras (quotes).
 * As frases são carregadas de um arquivo CSV localizado em 'resources/quotes.csv'.
 */
@Service
public class QuoteService {

    private final List<String> quotes = new ArrayList<>();

    /**
     * Construtor padrão que carrega as quotes do arquivo CSV.
     * O arquivo deve estar em 'src/main/resources/quotes.csv'.
     */
    public QuoteService() {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(getClass().getClassLoader().getResourceAsStream("quotes.csv")))) {

            String linha;
            while ((linha = br.readLine()) != null) {
                quotes.add(linha);
            }
        } catch (IOException | NullPointerException e) {
            System.out.println("⚠️ Erro ao carregar quotes: " + e.getMessage());
        }
    }

    /**
     * Retorna uma quote aleatória da lista carregada.
     *
     * @return Frase inspiradora ou mensagem padrão se não houver quotes
     */
    public String getQuoteAleatoria() {
        if (quotes.isEmpty()) return "Nenhuma quote disponível.";
        Random random = new Random();
        return quotes.get(random.nextInt(quotes.size()));
    }
}
