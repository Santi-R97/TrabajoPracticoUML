// Nombre: Rodriguez Santiago Gabriel
package Actividad5;

public class Actividad5 {

    public static void main(String[] args) {
        Propietario prop = new Propietario("Carlos Díaz", "40111222");

    // Composición: la placa se crea dentro de la computadora
        Computadora pc = new Computadora("Lenovo", "SN-ABCD-1234", "B550 Aorus Elite", "AMD B550");

    // Asociación bidireccional
        pc.setPropietario(prop);

        System.out.println(pc);
        System.out.println("Propietario de la PC: " + pc.getPropietario());
        System.out.println("PC del propietario: " + prop.getComputadora());
        System.out.println("Placa madre: " + pc.getPlacaMadre());
    }

}
