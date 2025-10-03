// Nombre: Rodriguez Santiago Gabriel
package Actividad12;

public class Calculadora {
    // Dependencia de uso: usa Impuesto como parámetro, no lo guarda como atributo
    public void calcular(Impuesto impuesto) {
        if (impuesto == null || impuesto.getContribuyente() == null) {
            System.out.println("No hay datos de impuesto o contribuyente.");
            return;
        }
        System.out.println("Calculando impuesto de " 
                + impuesto.getContribuyente().getNombre()
                + " (CUIL " + impuesto.getContribuyente().getCuil() + "): "
                + impuesto.getMonto());
    }
}
