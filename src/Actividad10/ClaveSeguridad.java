// Nombre: Rodriguez Santiago Gabriel
package Actividad10;

import java.time.LocalDateTime;

public class ClaveSeguridad {
    private String codigo;
    private LocalDateTime ultimaModificacion;

    ClaveSeguridad(String codigo, LocalDateTime ultimaModificacion) {
        this.codigo = codigo;
        this.ultimaModificacion = ultimaModificacion;
    }

    public String getCodigo() { return codigo; }
    public LocalDateTime getUltimaModificacion() { return ultimaModificacion; }

    // Permite cambiar la clave sin reemplazar el objeto (sigue siendo composición)
    public void actualizar(String nuevoCodigo) {
        this.codigo = nuevoCodigo;
        this.ultimaModificacion = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "ClaveSeguridad{codigo='" + codigo + "', ultimaModificacion=" + ultimaModificacion + "}";
    }
}
