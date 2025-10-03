// Nombre: Rodriguez Santiago Gabriel
package Actividad1;

import java.time.LocalDate;

public class Actividad1 {

    public static void main(String[] args) {
                Titular t = new Titular("Ana Gómez", "38123456");

        // Composición: el pasaporte crea su propia foto
        Pasaporte p = new Pasaporte("AR-123456", LocalDate.of(2024, 6, 15), "ana_2024.jpg", "jpg");

        // Asociación bidireccional: vincula ambos lados de forma segura
        p.setTitular(t);

        System.out.println(p);
        System.out.println("Titular del pasaporte: " + p.getTitular());
        System.out.println("Pasaporte del titular: " + t.getPasaporte());
    }

}
