/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package c12026.clase4;

import javax.swing.JOptionPane;

/**
 *
 * @author viti
 */
public class C12026Clase4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String valorMetodo="";
        miPrimerMetodo();
        valorMetodo=miSegundoMetodo();
        JOptionPane.showMessageDialog(null, valorMetodo);
        
        miTercerMetodo("Un ingeniero en info empieza ganando", 600000);
       
        for (int i = 0; i < 5; i++) {
            miTercerMetodo("Un mecanico gana", 1000000);
        }
    }
    
    public static void miPrimerMetodo(){
        JOptionPane.showMessageDialog(null, "Este es  mi primer metodo");
    
    }
    
    public static String miSegundoMetodo(){
        return "Triste por elecciones o Feliz";
    }
    
    public static void miTercerMetodo(String data, double salario){
        JOptionPane.showMessageDialog(null, data + " " + salario);
    
    }
    
    
    
    
}
