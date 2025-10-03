// Nombre: Rodriguez Santiago Gabriel
package Actividad2;

public class Actividad2 {

    public static void main(String[] args) {
                // Objetos independientes (agregación)
        Bateria b = new Bateria("BLP-7X", 5000);
        Usuario u = new Usuario("Sofía Pérez", "40123456");

        // Celular recibe la batería creada afuera
        Celular c = new Celular("356789012345678", "Samsung", "S23", b);

        // Asociación bidireccional 1:1
        c.setUsuario(u);

        System.out.println(c);
        System.out.println("Batería del celular: " + c.getBateria());
        System.out.println("Usuario del celular: " + c.getUsuario());
        System.out.println("Celular del usuario: " + u.getCelular());
    }

}
