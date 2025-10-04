/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Cuenta;
import Modelo.ResultadoOperacion;
import Vista.VistaConsola;

/**
 *
 * @author camilocardonasuarez
 */
public class ControladorCuenta {
    private final VistaConsola vista;
    private final Cuenta cuenta;

    public ControladorCuenta(VistaConsola vista, Cuenta cuenta) {
        this.vista = vista;
        this.cuenta = cuenta;
    }

    public void mostrarDatos() {
        vista.mostrarLinea("=== (a) Datos de la cuenta ===");
        vista.mostrarLinea(cuenta.datosComoTexto());
    }

    public void reembolsar(double monto, String motivo) {
        vista.mostrarLinea("=== (b) Reembolso al saldo ===");
        ResultadoOperacion r = cuenta.reembolsar(monto, motivo);
        vista.mostrarResultado(r, "Reembolso", monto, cuenta.getSaldo());
    }

    public void consignar(double monto) {
        vista.mostrarLinea("=== (c) Consignación ===");
        ResultadoOperacion r = cuenta.depositar(monto);
        vista.mostrarResultado(r, "Consignación", monto, cuenta.getSaldo());
    }

    public void retirar(double monto) {
        vista.mostrarLinea("=== (d) Retiro ===");
        ResultadoOperacion r = cuenta.retirar(monto);
        vista.mostrarResultado(r, "Retiro", monto, cuenta.getSaldo());
    }
    
}
