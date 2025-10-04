/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import Modelo.ResultadoOperacion;
/**
 *
 * @author camilocardonasuarez
 */
public class VistaConsola {
    public void mostrarLinea(String s) {
        System.out.println(s);
    }

    public void mostrarResultado(ResultadoOperacion r, String operacion, double monto, double saldoFinal) {
        String msg;
        switch (r) {
            case EXITO -> msg = operacion + " exitoso. Monto: $" + String.format("%.2f", monto)
                    + " | Nuevo saldo: $" + String.format("%.2f", saldoFinal);
            case ERROR_MONTO_INVALIDO -> msg = "No se pudo realizar " + operacion + ": monto inválido.";
            case FONDOS_INSUFICIENTES -> msg = "No se pudo realizar " + operacion + ": fondos insuficientes."
                    + " | Saldo actual: $" + String.format("%.2f", saldoFinal);
            default -> msg = "Resultado desconocido.";
        }
        System.out.println(msg);
    }
    
}
