// Nombre: Rodriguez Santiago Gabriel
package Actividad10;

public class Actividad10 {

    public static void main(String[] args) {
        Titular t = new Titular("Laura Gómez", "40123456");

        // Composición: la cuenta crea su ClaveSeguridad internamente
        CuentaBancaria cta = new CuentaBancaria("0000003100001234567890", 150000.0, "ABC123");

        // Asociación bidireccional
        cta.setTitular(t);

        // Muestras
        System.out.println(cta);
        System.out.println("Titular de la cuenta: " + cta.getTitular());
        System.out.println("Cuenta del titular: " + t.getCuenta());

        // Cambiar clave (no reemplaza el objeto, solo lo actualiza)
        cta.cambiarClave("XYZ987");
        System.out.println("Clave actualizada: " + cta.getClaveSeguridad());

        // Operaciones
        cta.depositar(5000);
        cta.extraer(1200);
        System.out.println("Saldo final: " + cta.getSaldo());
    }

}
