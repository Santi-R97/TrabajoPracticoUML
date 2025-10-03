//Nombre: Rodriguez Santiago Gabriel
package Actividad13;

public class Actividad13 {

    public static void main(String[] args) {
        Usuario u = new Usuario("Sofia Ramos", "sofia@mail.com");

        GeneradorQR gen = new GeneradorQR();
        gen.generar("USR-2025-XYZ", u); // dependencia de CREACIÓN
    }

}
