public class Main {
    public static void main(String[] args) {
        Cancion c1 = new Cancion("Bohemian Rhapsody", "Queen", 354);
        Cancion c2 = new Cancion("Thunderstruck", "AC/DC", 292);
        Cancion c3 = new Cancion("Under Pressure", "Queen", 248);

        Playlist rock = new Playlist("Rock clasico");
        rock.agregarCancion(c1);
        rock.agregarCancion(c2);
        rock.agregarCancion(c3);

        rock.mostrarPlaylist();
        System.out.println("Canciones: " + rock.getNumeroCanciones());
        System.out.println("Duracion total: " + rock.calcularDuracionTotal() + " segundos");
    }
}