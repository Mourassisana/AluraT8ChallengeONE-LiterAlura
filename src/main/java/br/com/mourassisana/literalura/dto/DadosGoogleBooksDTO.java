package br.com.mourassisana.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/**
 * DTO que representa a estrutura da resposta da API do Google Books.
 * Utilizado para mapear os dados recebidos e convertê-los em {@link LivroDTO}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DadosGoogleBooksDTO {

    private List<Item> items;

    public List<Item> getItems() {
        return items;
    }

    public LivroDTO toLivroDTO() {
        if (items == null || items.isEmpty()) return null;

        VolumeInfo info = items.get(0).getVolumeInfo();
        LivroDTO dto = new LivroDTO();
        dto.setTitulo(info.getTitle());
        dto.setAutor(info.getAuthors() != null && !info.getAuthors().isEmpty()
                ? info.getAuthors().get(0)
                : "Autor desconhecido");
        dto.setIdioma(info.getLanguage());
        dto.setFonte("Google Books");
        return dto;
    }

    public static class Item {
        private VolumeInfo volumeInfo;

        public VolumeInfo getVolumeInfo() {
            return volumeInfo;
        }

        public void setVolumeInfo(VolumeInfo volumeInfo) {
            this.volumeInfo = volumeInfo;
        }
    }

    public static class VolumeInfo {
        private String title;
        private List<String> authors;
        private String language;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public List<String> getAuthors() {
            return authors;
        }

        public void setAuthors(List<String> authors) {
            this.authors = authors;
        }

        public String getLanguage() {
            return language;
        }

        public void setLanguage(String language) {
            this.language = language;
        }
    }
}
