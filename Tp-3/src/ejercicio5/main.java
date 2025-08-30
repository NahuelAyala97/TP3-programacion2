/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5;

/**
 *
 * @author PC
 */
public class main {
     public static void main(String[] args) {
     
         NaveEspacial nave1 = new NaveEspacial();
         
         nave1.setNombre("Apolo 1");
         
         nave1.despegar(true);
         nave1.avanzar(50);
         nave1.recargarCombustible(50);
         nave1.avanzar(60);
         nave1.avanzar(50);
         nave1.mostrarEstado();
     }
}
