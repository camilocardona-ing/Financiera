/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author camilocardonasuarez
 */
public abstract class  Cuenta {
    protected String titular;
    protected String numero; 
    protected double saldo;

    public Cuenta(String titular, String numero, double saldoInicial) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = Math.max(0.0, saldoInicial);
    }

    public String getTitular() { return titular; }
    public String getNumero()  { return numero;  }
    public double getSaldo()   { return saldo;   }

    public ResultadoOperacion depositar(double monto) {
        if (monto <= 0) return ResultadoOperacion.ERROR_MONTO_INVALIDO;
        this.saldo += monto;
        return ResultadoOperacion.EXITO;
    }
    public ResultadoOperacion depositar(double monto, String referencia) {
        return depositar(monto);
    }

    public ResultadoOperacion reembolsar(double monto, String motivo) {
        return depositar(monto);
    }
    public abstract ResultadoOperacion retirar(double monto);

    public String datosComoTexto() {
        return "Titular: " + titular +
               " | Cuenta: " + numero +
               " | Saldo: $" + String.format("%.2f", saldo);
    }
    
}
