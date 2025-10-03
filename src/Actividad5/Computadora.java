// Nombre: Rodriguez Santiago Gabriel
package Actividad5;

public class Computadora {
    private String marca;
    private String numeroSerie;

    // Composición 1:1
    private PlacaMadre placaMadre;

    // Asociación bidireccional 1:1
    private Propietario propietario;

    public Computadora(String marca, String numeroSerie,
                       String modeloPlaca, String chipsetPlaca) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        // composición: creación interna y sin setter para reemplazarla
        this.placaMadre = new PlacaMadre(modeloPlaca, chipsetPlaca);
    }

    public String getMarca() { return marca; }
    public String getNumeroSerie() { return numeroSerie; }
    public PlacaMadre getPlacaMadre() { return placaMadre; }
    public Propietario getPropietario() { return propietario; }

    public void setPropietario(Propietario p) {
        if (this.propietario == p) return;
        Propietario anterior = this.propietario;
        this.propietario = p;
        if (anterior != null) anterior.setComputadora(null);
        if (p != null && p.getComputadora() != this) p.setComputadora(this);
    }

    @Override
    public String toString() {
        return "Computadora{marca='" + marca + "', numeroSerie='" + numeroSerie +
               "', placaMadre=" + placaMadre + "}";
    }
}
