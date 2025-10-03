// Nombre: Rodriguez Santiago Gabriel
package Actividad12;

public class Actividad12 {

    public static void main(String[] args) {
        Contribuyente c = new Contribuyente("María Pérez", "27-12345678-9");
        Impuesto imp = new Impuesto(125000.00, c);

        Calculadora calc = new Calculadora();
        calc.calcular(imp); // dependencia de uso
    }

}
