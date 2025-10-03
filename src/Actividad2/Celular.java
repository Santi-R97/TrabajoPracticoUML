// Nombre: Rodriguez Santiago Gabriel
package Actividad2;

public class Celular {
        private String imei;
    private String marca;
    private String modelo;

    // Agregación 1:1 -> se recibe desde afuera
    private Bateria bateria;

    // Asociación bidireccional 1:1
    private Usuario usuario;

    public Celular(String imei, String marca, String modelo, Bateria bateria) {
        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria; // agregación: referencia a un objeto externo
    }

    public String getImei() { return imei; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public Bateria getBateria() { return bateria; }

    /** Permite reemplazar la batería (agregación = ciclo de vida independiente). */
    public void setBateria(Bateria bateria) { this.bateria = bateria; }

    public Usuario getUsuario() { return usuario; }

    /** Sincroniza la asociación bidireccional. */
    public void setUsuario(Usuario u) {
        if (this.usuario == u) return;
        Usuario anterior = this.usuario;
        this.usuario = u;
        if (anterior != null) anterior.setCelular(null);
        if (u != null && u.getCelular() != this) u.setCelular(this);
    }

    @Override
    public String toString() {
        return "Celular{imei='" + imei + "', marca='" + marca + "', modelo='" + modelo +
               "', bateria=" + bateria + "}";
    }
}
