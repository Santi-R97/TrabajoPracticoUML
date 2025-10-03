// Nombre: Rodriguez Santiago Gabriel
package Actividad4;

import java.time.LocalDate;

public class Actividad4 {

    public static void main(String[] args) {
        Banco b = new Banco("Banco Río", "30-12345678-9");
        Cliente c = new Cliente("María López", "38111222");

        TarjetaDeCredito t = new TarjetaDeCredito("4509 1234 5678 9010",
                LocalDate.of(2027, 12, 31), b);

        // Asociación bidireccional
        t.setCliente(c);

        System.out.println(t);
        System.out.println("Cliente de la tarjeta: " + t.getCliente());
        System.out.println("Banco de la tarjeta: " + t.getBanco());
        System.out.println("Tarjeta del cliente: " + c.getTarjeta());    
    }

}
