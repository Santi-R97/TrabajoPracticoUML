// Nombre: Rodriguez Santiago Gabriel
package Actividad7;

public class Vehiculo {
    private String patente;
    private String modelo;

    // Agregación
    private Motor motor;

    // Asociación bidireccional 1:1
    private Conductor conductor;

    public Vehiculo(String patente, String modelo, Motor motor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor;
    }

    public String getPatente() { return patente; }
    public String getModelo() { return modelo; }
    public Motor getMotor() { return motor; }
    public Conductor getConductor() { return conductor; }

    public void setMotor(Motor motor) { this.motor = motor; }

    public void setConductor(Conductor c) {
        if (this.conductor == c) return;
        Conductor anterior = this.conductor;
        this.conductor = c;
        if (anterior != null) anterior.setVehiculo(null);
        if (c != null && c.getVehiculo() != this) c.setVehiculo(this);
    }

    @Override
    public String toString() {
        return "Vehiculo{patente='" + patente + "', modelo='" + modelo +
               "', motor=" + motor + "}";
    }
}
