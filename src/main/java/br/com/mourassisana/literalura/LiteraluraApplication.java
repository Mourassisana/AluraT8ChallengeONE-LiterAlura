package br.com.mourassisana.literalura;

import br.com.mourassisana.literalura.principal.Principal;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 * Classe principal que inicia a aplicação Literalura.
 * Responsável por executar o menu interativo com suporte ao Spring Boot.
 */
@SpringBootApplication
public class LiteraluraApplication {

	/**
	 * Método main que inicia a aplicação.
	 *
	 * @param args argumentos de linha de comando (não utilizados)
	 */
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LiteraluraApplication.class, args);
		Principal principal = context.getBean(Principal.class);
		principal.exibirMenu();
	}
}
