// Nombre: Rodriguez Santiago Gabriel
package Actividad10;

public class Titular {
    private String nombre;
    private String dni;

    // Asociación bidireccional 1:1
    private CuentaBancaria cuenta;

    public Titular(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public CuentaBancaria getCuenta() { return cuenta; }

    public void setCuenta(CuentaBancaria c) {
        if (this.cuenta == c) return;
        CuentaBancaria anterior = this.cuenta;
        this.cuenta = c;
        if (anterior != null) anterior.setTitular(null);
        if (c != null && c.getTitular() != this) c.setTitular(this);
    }

    @Override
    public String toString() {
        return "Titular{nombre='" + nombre + "', dni='" + dni + "'}";
    }
}
