// Nombre: Rodriguez Santiago Gabriel
package Actividad4;

public class Cliente {
    private String nombre;
    private String dni;

    // Asociación bidireccional 1:1
    private TarjetaDeCredito tarjeta;

    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }

    public TarjetaDeCredito getTarjeta() { return tarjeta; }

    public void setTarjeta(TarjetaDeCredito t) {
        if (this.tarjeta == t) return;
        TarjetaDeCredito anterior = this.tarjeta;
        this.tarjeta = t;
        if (anterior != null) anterior.setCliente(null);
        if (t != null && t.getCliente() != this) t.setCliente(this);
    }

    @Override
    public String toString() {
        return "Cliente{nombre='" + nombre + "', dni='" + dni + "'}";
    }
}
