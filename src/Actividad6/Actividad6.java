// Nombre: Rodriguez Santiago Gabriel
package Actividad6;

import java.time.LocalDate;
import java.time.LocalTime;

public class Actividad6 {

    public static void main(String[] args) {
        Cliente cli = new Cliente("Lucía Pérez", "3811-223344");
        Mesa m1 = new Mesa(12, 4);

        Reserva r = new Reserva(LocalDate.of(2025, 10, 6),
                                LocalTime.of(20, 30), cli, m1);

        System.out.println(r);
        System.out.println("Cliente de la reserva: " + r.getCliente());
        System.out.println("Mesa asignada: " + r.getMesa());

        // Demostración de agregación: cambiar la mesa
        r.setMesa(new Mesa(5, 2));
        System.out.println("Mesa actualizada: " + r.getMesa());        
    }

}
