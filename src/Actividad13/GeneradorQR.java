// Nombre: Rodriguez Santiago Gabriel
package Actividad13;

public class GeneradorQR {
    // DEPENDENCIA DE CREACIÓN:
    // crea un CodigoQR dentro del método y no lo guarda como atributo.
    public void generar(String valor, Usuario usuario) {
        CodigoQR qr = new CodigoQR(valor, usuario); // creación interna
        System.out.println("QR generado: " + qr);
    }
}
