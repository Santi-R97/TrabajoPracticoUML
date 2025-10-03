// Nombre: Rodriguez Santiago Gabriel
package Actividad7;

public class Actividad7 {

    public static void main(String[] args) {
        Motor m = new Motor("Nafta 2.0", "MSN-778899");
        Conductor c = new Conductor("Diego Torres", "B-1234567");

        // Agregación: el motor ya existe y se inyecta
        Vehiculo v = new Vehiculo("AB123CD", "Fiat Cronos", m);

        // Asociación bidireccional 1:1
        v.setConductor(c);

        System.out.println(v);
        System.out.println("Motor del vehículo: " + v.getMotor());
        System.out.println("Conductor del vehículo: " + v.getConductor());
        System.out.println("Vehículo del conductor: " + c.getVehiculo());

        // Demostración de agregación: cambiar el motor
        v.setMotor(new Motor("GNC 1.6", "MSN-990011"));
        System.out.println("Motor actualizado: " + v.getMotor());
    }

}
