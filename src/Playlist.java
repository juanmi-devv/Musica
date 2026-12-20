import java.util.ArrayList;
/**
 * Representa a una lista de canciones.
 *
 * Se encarga de guardar el nombre de la lista de reproducción y la
 * lista de canciones.
 */
public class Playlist {

    private String nombre;
    private ArrayList<Cancion> canciones;
    /**
     * Crea una lista de reproducción vacía con el nombre indicado.
     *
     * @param nombre nombre de la lista de reproducción
     */
    public Playlist(String nombre) {
        this.nombre = nombre;
        this.canciones = new ArrayList<>();
    }
    /**
     * Añade una canción a la lista de reproducción.
     *
     * @param cancion canción que se quiere agregar
     * */
    public void agregarCancion(Cancion cancion) {
        canciones.add(cancion);
    }
    /**
     * Devuelve el númeor total de canciones en la lista de reproducción
     *
     * @return cantidad de canciones almacenadas.
     */
    public int getNumeroCanciones() {
        return canciones.size();
    }
    /**
     * Calcula la duración total de todas las canciones de la lista.
     *
     * @return suma total de los segundos de las canciones.
     */
    public int calcularDuracionTotal() {
        int total = 0;

        for (Cancion c : canciones) {
            total += c.getDuracionSegundos();
        }

        return total;
    }
    /**
     * Muestra por la consola el nombre de la lista
     * y todas sus canciones.
     */
    public void mostrarPlaylist() {
        System.out.println("=== LISTA DE REPRODUCCION: " + nombre + " ===");
        for (Cancion c : canciones) {
            System.out.println("- " + c.getTitulo() + " (" + c.getArtista() + ") - " + c.getDuracionSegundos() + " s");
        }
    }

    /**
     * Cuenta cuántas canciones pertenecen a un artista concreto
     *
     * @param artista nombre del artista o grupo a buscar.
     * @return número de canciones del artista.
     */
    public int contarCancionesDeArtista(String artista) {
        int contador = 0;
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                contador = contador + 1;
            }
        }
        return contador;
    }

    /**
     * Busca la primera canción que coincida exactamente con
     * el título indicado.
     *
     * @param titulo titulo de la cancion a buscar.
     * @return la canción o null si no existe
     */
    public Cancion buscarPorTitulo(String titulo) {
        for (Cancion c : canciones) {
            if (c.getTitulo().equals(titulo)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Busca la canción que mas duración tiene.
     *
     * @return la canción o null si no existe.
     */
    public Cancion cancionMasLarga() {
        Cancion masLarga = null;
        for (Cancion c : canciones) {
            if (masLarga == null || c.getDuracionSegundos() > masLarga.getDuracionSegundos()) {
                masLarga = c;
            }
        }
        return masLarga;
    }

    /**
     * Elimina la canción con ese título
     * @param titulo título de la canción a eliminar.
     * @return true si se eliminó la canción o false si no.
     */
    public boolean eliminarCancion(String titulo) {
        Cancion c = buscarPorTitulo(titulo);
        if (c != null) {
            canciones.remove(c);
            return true;
        }
        return false;
    }

    /**
     * Muestra por pantalla los títulos de las canciones de un artista concreto
     *
     * @param artista nombre del artista o grupo a filtrar.
     */
    public void mostrarCancionesDeArtista(String artista) {
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                System.out.println("- " + c.getTitulo());
            }
        }
    }

    /**
     * Calcula la duración media de las canciones.
     *
     * @return la duración media en segundos, o 0 si la playlist está vacía
     */
    public double calcularDuracionMedia() {
        if (canciones.isEmpty()) {
            return 0;
        }
        double total = calcularDuracionTotal();
        return total / canciones.size();
    }
}
