public class Main {
    public static void main(String[] args) {
        Cancion c1 = new Cancion("Bohemian Rhapsody", "Queen", 354);
        Cancion c2 = new Cancion("Thunderstruck", "AC/DC", 292);
        Cancion c3 = new Cancion("Under Pressure", "Queen", 248);
        Cancion c4 = new Cancion("Back in Black", "AC/DC", 255);

        Playlist rock = new Playlist("Rock clasico");
        rock.agregarCancion(c1);
        rock.agregarCancion(c2);
        rock.agregarCancion(c3);
        rock.agregarCancion(c4);

        rock.mostrarPlaylist();
        System.out.println("Canciones: " + rock.getNumeroCanciones());
        System.out.println("Duracion total: " + rock.calcularDuracionTotal() + " segundos");

        // Paso 1: Contar
        System.out.println("Canciones de Queen: " + rock.contarCancionesDeArtista("Queen"));
        System.out.println("Canciones de AC/DC: " + rock.contarCancionesDeArtista("AC/DC"));
        System.out.println("Canciones de Abba: " + rock.contarCancionesDeArtista("Abba"));

        // Paso 2: Buscar
        Cancion encontrada = rock.buscarPorTitulo("Thunderstruck");
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.getTitulo() + " de " + encontrada.getArtista());
        }
        if (rock.buscarPorTitulo("Imagine") == null) {
            System.out.println("Imagine no esta en la playlist");
        }

        // Paso 3: La mas larga
        Cancion larga = rock.cancionMasLarga();
        System.out.println("La mas larga: " + larga.getTitulo() + " (" + larga.getDuracionSegundos() + " s)");

        // Paso 4: Eliminar
        System.out.println("Eliminar Under Pressure: " + rock.eliminarCancion("Under Pressure"));
        System.out.println("Eliminar Imagine: " + rock.eliminarCancion("Imagine"));
        System.out.println("Canciones ahora: " + rock.getNumeroCanciones());
        rock.mostrarPlaylist();

        // Reto
        rock.mostrarCancionesDeArtista("Queen");
        System.out.println("Duracion media: " + rock.calcularDuracionMedia());

    }
}