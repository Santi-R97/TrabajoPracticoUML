// Nombre: Santiago Gabriel Rodriguez
package Actividad1;

public class Titular {
    private String nombre;
    private String dni;

    // Asociación bidireccional 1:1
    private Pasaporte pasaporte;

    public Titular(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }

    public Pasaporte getPasaporte() { return pasaporte; }

    public void setPasaporte(Pasaporte p) {
        if (this.pasaporte == p) return;        // ya está
        // Rompe la asociación anterior si existía
        Pasaporte anterior = this.pasaporte;
        this.pasaporte = p;
        if (anterior != null) {
            anterior.setTitular(null);          // corta del otro lado
        }
        if (p != null && p.getTitular() != this) {
            p.setTitular(this);                 // sincroniza del otro lado
        }
    }

    @Override
    public String toString() {
        return "Titular{nombre='" + nombre + "', dni='" + dni + "'}";
    }
}
