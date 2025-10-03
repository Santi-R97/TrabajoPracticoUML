// Nombre: Rodriguez Santiago Gabriel
package Actividad12;

public class Contribuyente {
    private String nombre;
    private String cuil; // String para no perder ceros a la izquierda

    public Contribuyente(String nombre, String cuil) {
        this.nombre = nombre;
        this.cuil = cuil;
    }

    public String getNombre() { return nombre; }
    public String getCuil() { return cuil; }

    @Override
    public String toString() {
        return "Contribuyente{nombre='" + nombre + "', cuil='" + cuil + "'}";
    }
}
