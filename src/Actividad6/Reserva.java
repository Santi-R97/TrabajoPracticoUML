// Nombre: Rodriguez Santiago Gabriel
package Actividad6;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {
    private LocalDate fecha;
    private LocalTime hora;

    // Asociación unidireccional
    private Cliente cliente;

    // Agregación
    private Mesa mesa;

    public Reserva(LocalDate fecha, LocalTime hora, Cliente cliente, Mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.cliente = cliente;
        this.mesa = mesa;
    }

    public LocalDate getFecha() { return fecha; }
    public LocalTime getHora() { return hora; }
    public Cliente getCliente() { return cliente; }
    public Mesa getMesa() { return mesa; }

    // Se permite el reemplazo de la mesa
    public void setMesa(Mesa mesa) { this.mesa = mesa; }

    @Override
    public String toString() {
        return "Reserva{fecha=" + fecha + ", hora=" + hora +
               ", cliente=" + cliente + ", mesa=" + mesa + "}";
    }
}
