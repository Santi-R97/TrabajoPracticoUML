// Nombre: Rodriguez Santiago Gabriel
package Actividad4;

import java.time.LocalDate;

public class TarjetaDeCredito {
    private String numero;          // mantener como String para no perder ceros a la izquierda
    private LocalDate fechaVencimiento;

    // Agregación
    private Banco banco;

    // Asociación bidireccional 1:1
    private Cliente cliente;

    public TarjetaDeCredito(String numero, LocalDate fechaVencimiento, Banco banco) {
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
        this.banco = banco;
    }

    public String getNumero() { return numero; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public Banco getBanco() { return banco; }
    public Cliente getCliente() { return cliente; }

    public void setBanco(Banco banco) { this.banco = banco; }

    public void setCliente(Cliente c) {
        if (this.cliente == c) return;
        Cliente anterior = this.cliente;
        this.cliente = c;
        if (anterior != null) anterior.setTarjeta(null);
        if (c != null && c.getTarjeta() != this) c.setTarjeta(this);
    }

    @Override
    public String toString() {
        return "TarjetaDeCredito{numero='" + numero + "', fechaVencimiento=" + fechaVencimiento +
               ", banco=" + banco + "}";
    }
}
