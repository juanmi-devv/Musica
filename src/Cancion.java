/**
 * Representa una canción de una lista de reproducción.
 * Guarda su título, su artista y su duración en segundos.
 * */
public class Cancion {

    private String titulo;
    private String artista;
    private int duracion;

    /**
     * Crea una canción con sus tres datos.
     *
     * @param titulo   titulo de la canción
     * @param artista  nombre del artista o grupo
     * @param duracion duración total en segundos
     * */

    public Cancion (String titulo, String artista, int duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
    }

    /**
     * Devuelve el título de la canción
     * @return el título de la canción
     * */

    public String getTitulo() {

        return titulo;
    }
    /**
     * Devuelve el artista o título de la canción
     *
     * @return el nombre del artista o grupo.
     */
    public String getArtista() {
        return artista;
    }

    /**
     * Devuelve la duracion de la cancion en segundos.
     *
     * @return la total en segundos
     */

    public int getDuracionSegundos() {
        return duracion;
    }
}