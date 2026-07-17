package com.pmact2_t4.springboot_aplicattions.models.dto;

public class AlbumDTO {
     private String titulo, artista, genero, cancion_principal;
     private int anio, num_canciones, id;
     public String getTitulo() {
         return titulo;
     }
     public int getId() {
        return id;
    }
     public void setId(int id) {
         this.id = id;
     }
     public void setTitulo(String titulo) {
         this.titulo = titulo;
     }
     public String getArtista() {
         return artista;
     }
     public void setArtista(String artista) {
         this.artista = artista;
     }
     public String getGenero() {
         return genero;
     }
     public void setGenero(String genero) {
         this.genero = genero;
     }
     public String getCancion_principal() {
         return cancion_principal;
     }
     public void setCancion_principal(String cancion_principal) {
         this.cancion_principal = cancion_principal;
     }
     public int getAnio() {
         return anio;
     }
     public void setAnio(int anio) {
         this.anio = anio;
     }
     public int getNum_canciones() {
         return num_canciones;
     }
     public void setNum_canciones(int num_canciones) {
         this.num_canciones = num_canciones;
     }

}
