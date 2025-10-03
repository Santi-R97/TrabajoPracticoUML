// Nombre: Rodriguez Santiago Gabriel
package Actividad2;

public class Usuario {
        private String nombre;
    private String dni;

    // Asociación bidireccional 1:1
    private Celular celular;

    public Usuario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }

    public Celular getCelular() { return celular; }

    public void setCelular(Celular c) {
        if (this.celular == c) return;
        Celular anterior = this.celular;
        this.celular = c;
        if (anterior != null) anterior.setUsuario(null);
        if (c != null && c.getUsuario() != this) c.setUsuario(this);
    }

    @Override
    public String toString() {
        return "Usuario{nombre='" + nombre + "', dni='" + dni + "'}";
    }
}
