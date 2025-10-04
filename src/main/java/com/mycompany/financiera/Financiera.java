/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.financiera;

import Modelo.Cuenta;
import Modelo.CuentaAhorros;
import Controlador.ControladorCuenta;
import Vista.VistaConsola;

/**
 *
 * @author camilocardonasuarez
 */
public class Financiera {

    public static void main(String[] args) {
    
        Cuenta cuenta = new CuentaAhorros("Camilo Cardona", "AHO-001-2025", 50000.0);

        VistaConsola vista = new VistaConsola();
        ControladorCuenta controlador = new ControladorCuenta(vista, cuenta);

        controlador.mostrarDatos();           
        controlador.reembolsar(15000, "Ajuste"); 
        controlador.consignar(20000);             
        controlador.retirar(70000);               
        controlador.retirar(30000);               

    }
}
