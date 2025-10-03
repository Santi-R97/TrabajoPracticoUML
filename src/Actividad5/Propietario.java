// Nombre: Rodriguez Santiago Gabriel
package Actividad5;

public class Propietario {
    private String nombre;
    private String dni;

    // Asociación bidireccional 1:1
    private Computadora computadora;

    public Propietario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public Computadora getComputadora() { return computadora; }

    public void setComputadora(Computadora c) {
        if (this.computadora == c) return;
        Computadora anterior = this.computadora;
        this.computadora = c;
        if (anterior != null) anterior.setPropietario(null);
        if (c != null && c.getPropietario() != this) c.setPropietario(this);
    }

    @Override
    public String toString() {
        return "Propietario{nombre='" + nombre + "', dni='" + dni + "'}";
    }
}
