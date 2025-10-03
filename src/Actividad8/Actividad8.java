// Nombre: Rodriguez Santiago Gabriel
package Actividad8;

import java.time.LocalDate;

public class Actividad8 {

    public static void main(String[] args) {
        Usuario u1 = new Usuario("Ana Gómez", "ana@mail.com");

        // Documento crea su FirmaDigital (composición) y la firma la hace un Usuario externo (agregación)
        Documento doc = new Documento("Contrato", "Contenido del contrato...",
                "HASH-ABC123", LocalDate.of(2025, 10, 6), u1);

        System.out.println(doc);
        System.out.println("Usuario firmante: " + doc.getFirmaDigital().getUsuario());

        // Demostración de agregación: cambiar el usuario firmante
        Usuario u2 = new Usuario("Carlos Díaz", "carlos@mail.com");
        doc.getFirmaDigital().setUsuario(u2);
        System.out.println("Usuario firmante actualizado: " + doc.getFirmaDigital().getUsuario());
    }

}
