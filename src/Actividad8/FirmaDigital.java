// Nombre: Rodriguez Santiago Gabriel
package Actividad8;

import java.time.LocalDate;

public class FirmaDigital {
    private String codigoHash;
    private LocalDate fecha;

    // Agregación
    private Usuario usuario;

    FirmaDigital(String codigoHash, LocalDate fecha, Usuario usuario) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario = usuario;
    }

    public String getCodigoHash() { return codigoHash; }
    public LocalDate getFecha()   { return fecha; }
    public Usuario getUsuario()   { return usuario; }

    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    @Override
    public String toString() {
        return "FirmaDigital{codigoHash='" + codigoHash + "', fecha=" + fecha +
               ", usuario=" + usuario + "}";
    }
}
