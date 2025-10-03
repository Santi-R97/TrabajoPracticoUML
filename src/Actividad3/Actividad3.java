// Nombre: Rodriguez Santiago Gabriel
package Actividad3;

public class Actividad3 {

    public static void main(String[] args) {
        Autor a = new Autor("Jorge Luis Borges", "Argentina");
        Editorial e = new Editorial("Editorial Sur", "Calle Falsa 123");

        // Libro conoce a Autor (asociación unidireccional) y usa una Editorial externa (agregación)
        Libro l = new Libro("Ficciones", "978-0-123456-47-2", a, e);

        System.out.println(l);
        System.out.println("Autor del libro: " + l.getAutor());
        System.out.println("Editorial del libro: " + l.getEditorial());  
    }

}
