// Nombre: Rodriguez Santiago Gabriel
package Actividad10;

import java.time.LocalDateTime;

public class CuentaBancaria {
    private String cbu;     // String para no perder ceros a la izquierda
    private double saldo;

    // Composición 1:1
    private ClaveSeguridad claveSeguridad;

    // Asociación bidireccional 1:1
    private Titular titular;

    public CuentaBancaria(String cbu, double saldoInicial, String codigoInicial) {
        this.cbu = cbu;
        this.saldo = saldoInicial;
        this.claveSeguridad = new ClaveSeguridad(codigoInicial, LocalDateTime.now());
    }

    public String getCbu() { return cbu; }
    public double getSaldo() { return saldo; }
    public ClaveSeguridad getClaveSeguridad() { return claveSeguridad; }
    public Titular getTitular() { return titular; }

    public void depositar(double monto) { this.saldo += monto; }
    public void extraer(double monto) { this.saldo -= monto; }

    // Comodidad para cambiar la clave respetando COMPOSICIÓN
    public void cambiarClave(String nuevoCodigo) { this.claveSeguridad.actualizar(nuevoCodigo); }

    public void setTitular(Titular t) {
        if (this.titular == t) return;
        Titular anterior = this.titular;
        this.titular = t;
        if (anterior != null) anterior.setCuenta(null);
        if (t != null && t.getCuenta() != this) t.setCuenta(this);
    }

    @Override
    public String toString() {
        return "CuentaBancaria{cbu='" + cbu + "', saldo=" + saldo + ", " + claveSeguridad + "}";
    }
}
