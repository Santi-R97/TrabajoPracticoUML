// Nombre: Rodriguez Santiago Gabriel
package Actividad1;

import java.time.LocalDate;

public class Pasaporte {
    private String numero;
    private LocalDate fechaEmision;

    // Composición 1:1 -> el Pasaporte CREA y POSEE la Foto
    private Foto foto;

    // Asociación bidireccional 1:1 con Titular
    private Titular titular;

    /** Constructor mínimo (la foto se crea en este objeto). */
    public Pasaporte(String numero, LocalDate fechaEmision, String imagenFoto, String formatoFoto) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        // Composición: creación interna
        this.foto = new Foto(imagenFoto, formatoFoto);
    }

    public String getNumero() { return numero; }
    public LocalDate getFechaEmision() { return fechaEmision; }
    public Foto getFoto() { return foto; }

    public Titular getTitular() { return titular; }

    public void setTitular(Titular t) {
        if (this.titular == t) return;          // ya está
        Titular anterior = this.titular;
        this.titular = t;
        if (anterior != null) {
            anterior.setPasaporte(null);        // corta del otro lado
        }
        if (t != null && t.getPasaporte() != this) {
            t.setPasaporte(this);               // sincroniza del otro lado
        }
    }

    @Override
    public String toString() {
        return "Pasaporte{numero='" + numero + "', fechaEmision=" + fechaEmision + ", " + foto + "}";
    }
}
