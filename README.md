# LiterAlura 📚✨

**LiterAlura** é um sistema literário interativo desenvolvido como parte do **Desafio Literalura**, proposto pela 
**Alura** na trilha **Alura ONE**, em parceria com a **Oracle** e a **FIAP**.  
<br>Esse projeto foi criado por `Mourassisana`, como aprendizado e mão na massa! 
<br><br>Representa uma entrega completa, criativa e tecnicamente sólida — com direito a citações literárias, integração com APIs públicas e uma experiência de terminal que vai além do comum!

---

## 🎯 Funcionalidades

- 🔍 **Busca de livros por título**  
  Consulta à API Gutendex com fallback automático para a API do Google Books, garantindo resultados mesmo quando a fonte principal não retorna dados.


- 📚 **Listagem de livros cadastrados**  
  Exibe todos os livros salvos no banco de dados, com informações como título, autor, idioma e número de downloads.


- 👤 **Listagem de autores cadastrados**  
  Apresenta os autores registrados, com dados biográficos como ano de nascimento e falecimento.


- 📅 **Filtragem de autores vivos em determinado ano**  
  Permite consultar quais autores estavam vivos em um ano específico, com base nos dados disponíveis.


- 🌐 **Filtragem de livros por idioma**  
  Exibe livros cadastrados em idiomas como português, inglês, francês, espanhol, entre outros — com bandeiras no menu para uma experiência mais visual.


- 🏆 **Top 10 livros mais baixados**  
  Gera um ranking dos livros mais populares com base no número de downloads.


- 🔎 **Busca de autores por nome**  
  Realiza busca textual com operador `LIKE`, ignorando maiúsculas/minúsculas.


- ✨ **LiterAlura spells**  
  Uma opção especial no menu que exibe frases literárias de autores ou personagens — como se o sistema estivesse “lançando um feitiço literário”.  
  As citações são lidas de um arquivo `.csv` disponível no projeto e exibidas com ambientação no terminal.

---

## 🔍 Fontes de Dados

Este projeto busca livros em duas APIs públicas:

- [Gutendex](https://gutendex.com/)
- [Google Books](https://developers.google.com/books)

Se o livro não for encontrado no Gutendex, o sistema tenta buscar no Google Books. A fonte é registrada no banco de dados.

---

## 🛠️ Tecnologias e Boas Práticas

- **Java 17+**
- **Spring Boot**
- **Spring Data JPA**
- **PostgreSQL**
- **Jackson** para serialização JSON
- **Lombok** para redução de boilerplate
- **DTOs** com `@JsonProperty`, `@JsonInclude`, `@JsonIgnoreProperties`
- **Fallback inteligente** entre Gutendex e Google Books
- **Leitura de CSV** para injeção de citações literárias
- **Arquitetura limpa** com separação clara entre camadas:
    - `model`
    - `dto`
    - `controller`
    - `service`
    - `repository`
    - `principal`
- **Consultas personalizadas** com `@Query` no JPA
- **Documentação Javadoc** em todas as classes

---

## 🧠 Criatividade e Experiência

- 🖥️ **Terminal com mensagens literárias e estilizadas**  
  Frases de autores e personagens são exibidas com emojis e ambientação textual, criando uma experiência envolvente.


- ✨ **Opção “LiterAlura spells”**  
  Uma funcionalidade que simula o lançamento de feitiços literários, revelando citações inspiradoras com estilo e mistério.


- 🌐 **Menu de idiomas com bandeiras**  
  Idiomas como 🇬🇧 Inglês, 🇧🇷 Português, 🇫🇷 Francês, 🇪🇸 Espanhol e 🇩🇪 Alemão são exibidos com ícones visuais no terminal.

---

## 🎨 Extras

- 🎞️ Banner ASCII personalizado na inicialização
- 🧙‍♀️ Delay com `Thread.sleep()` para criar ambientação mística
- 📦 Projeto organizado e pronto para deploy ou evolução

---

## 🚀 Como executar

1. Clone o repositório
2. Configure o banco de dados PostgreSQL
3. Execute o projeto com Spring Boot
4. Interaja via terminal e descubra as vozes da LiterAlura

---

## 📁 Arquivos importantes

- `quotes.csv` → Frases literárias usadas na opção “LiterAlura spells”
- `banner.txt` → ASCII art exibido na inicialização
- `application.properties` → Configuração do banco e da aplicação

---

## 💬 Sobre a autora

Projeto desenvolvido por **Mourassisana**, como parte da trilha **G8** do programa **Alura ONE**.  
Apaixonada por literatura, arquitetura de software e experiências que unem tecnologia com alma.

---
## 🎓 Alura ONE — Oracle Next Education

**Alura ONE** é um programa educacional gratuito e 100% online, criado pela **Oracle** em parceria com a **Alura** e a **FIAP**, com foco em **formação tecnológica e empregabilidade**.

Voltado para pessoas que não tiveram acesso à educação de qualidade, o programa oferece uma jornada completa de até **700 horas de conteúdo**, dividida em duas etapas:

### 🧭 ONE Tech Foundation (7 meses)

- Introdução à programação
- Engenharia de prompt
- Especializações em:
    - Ciência de Dados com Python
    - Back-End com Spring
- Aplicação prática de IA generativa

### 🚀 ONE Tech Advanced (3 meses)

- Formação avançada em bancos de dados
- Automação com IA
- Infraestrutura de nuvem com certificação em **Oracle Cloud Infrastructure (OCI)**

---
## 📝 Licença

Este projeto está licenciado sob a [MIT License].  
Você pode usá-lo, modificá-lo e distribuí-lo livremente — com ou sem feitiços literários. 🔮

---