// Nombre: Rodriguez Santiago Gabriel
package Actividad11;

public class Actividad11 {

    public static void main(String[] args) {
        Artista a = new Artista("Daft Punk", "Electrónica");
        Cancion c = new Cancion("Harder, Better, Faster, Stronger", a);

        Reproductor r = new Reproductor();
        r.reproducir(c); // dependencia de uso
    }

}
