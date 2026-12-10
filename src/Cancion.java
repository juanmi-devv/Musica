public class Cancion {

    private String titulo;
    private String artista;
    private int duracion;

    // Creacion de la constructora.

    public Cancion (String titulo, String artista, int duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDuracionSegundos() {
        return duracion;
    }
}