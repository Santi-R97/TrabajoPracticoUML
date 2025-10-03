// Nombre: Rodriguez Santiago Gabriel
package Actividad8;

import java.time.LocalDate;

public class Documento {
    private String titulo;
    private String contenido;

    // Composición 1:1
    private FirmaDigital firmaDigital;

    public Documento(String titulo, String contenido,
                     String codigoHash, LocalDate fecha, Usuario usuarioFirmante) {
        this.titulo = titulo;
        this.contenido = contenido;
        // composición
        this.firmaDigital = new FirmaDigital(codigoHash, fecha, usuarioFirmante);
    }

    public String getTitulo()      { return titulo; }
    public String getContenido()   { return contenido; }
    public FirmaDigital getFirmaDigital() { return firmaDigital; }

    @Override
    public String toString() {
        return "Documento{titulo='" + titulo + "', contenido='" + contenido + "', " +
               "firmaDigital=" + firmaDigital + "}";
    }
}
