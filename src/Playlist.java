import java.util.ArrayList;

public class Playlist {

    private String nombre;
    private ArrayList<Cancion> canciones;

    public Playlist(String nombre) {
        this.nombre = nombre;
        this.canciones = new ArrayList<>();
    }

    public void agregarCancion(Cancion cancion) {
        canciones.add(cancion);
    }

    public int getNumeroCanciones() {
        return canciones.size();
    }

    public int calcularDuracionTotal() {
        int total = 0;

        for (Cancion c : canciones) {
            total += c.getDuracion();
        }

        return total;
    }

    public void mostrarPlaylist() {
        System.out.println("Playlist: " + nombre);
        for (Cancion c : canciones) {
            System.out.println("- " + c.getTitulo() + " (" + c.getArtista() + ") - " + c.getDuracion() + " s");
        }
    }
}
