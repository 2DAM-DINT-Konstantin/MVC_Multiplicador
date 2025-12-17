/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mvc;

/**
 *
 * @author konatasht
 */

import controlador.Controlador;
import modelo.Modelo;
import vista.Vista;

public class MVC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    
        Modelo mod = new Modelo();
        Vista view = new Vista();
        
        Controlador ctrl = new Controlador(view,mod);
        
        ctrl.iniciar();
        
        view.setVisible(true);
    }
    
}
