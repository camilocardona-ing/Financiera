/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author camilocardonasuarez
 */
public class CuentaAhorros extends Cuenta {
    private final double saldoMinimo;

    public CuentaAhorros(String titular, String numero, double saldoInicial) {
        this(titular, numero, saldoInicial, 10000.0); 
    }

    public CuentaAhorros(String titular, String numero, double saldoInicial, double saldoMinimo) {
        super(titular, numero, saldoInicial);
        this.saldoMinimo = Math.max(0.0, saldoMinimo);
    }

    @Override
    public ResultadoOperacion retirar(double monto) {
        if (monto <= 0) return ResultadoOperacion.ERROR_MONTO_INVALIDO;
        if (saldo - monto < saldoMinimo) return ResultadoOperacion.FONDOS_INSUFICIENTES;
        saldo -= monto;
        return ResultadoOperacion.EXITO;
    }
}
