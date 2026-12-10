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
            total += c.getDuracionSegundos();
        }

        return total;
    }

    public void mostrarPlaylist() {
        System.out.println("Playlist: " + nombre);
        for (Cancion c : canciones) {
            System.out.println("- " + c.getTitulo() + " (" + c.getArtista() + ") - " + c.getDuracionSegundos() + " s");
        }
    }

    // Paso 1: Contar
    public int contarCancionesDeArtista(String artista) {
        int contador = 0;
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                contador = contador + 1;
            }
        }
        return contador;
    }

    // Paso 2: Buscar
    public Cancion buscarPorTitulo(String titulo) {
        for (Cancion c : canciones) {
            if (c.getTitulo().equals(titulo)) {
                return c;
            }
        }
        return null;
    }

    // Paso 3: La cancion mas larga
    public Cancion cancionMasLarga() {
        Cancion masLarga = null;
        for (Cancion c : canciones) {
            if (masLarga == null || c.getDuracionSegundos() > masLarga.getDuracionSegundos()) {
                masLarga = c;
            }
        }
        return masLarga;
    }

    // Paso 4: Eliminar
    public boolean eliminarCancion(String titulo) {
        Cancion c = buscarPorTitulo(titulo);
        if (c != null) {
            canciones.remove(c);
            return true;
        }
        return false;
    }

    // Reto: Mostrar solo las canciones de un artista
    public void mostrarCancionesDeArtista(String artista) {
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                System.out.println("- " + c.getTitulo());
            }
        }
    }
}