/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

/**
 *
 * @author PC
 */
public class Gallina {
    private int idGallina;
    private int edad = 0;
    private int huevosPuestos = 0;
    
    public void setIdGallina(int id) {
        if (id > 0) {
            idGallina = id;
        }
    }
    
    public void ponerHuevo(int cantidadHuevos){
        if (cantidadHuevos > 0) {
            huevosPuestos += cantidadHuevos;
        }
    }
    
    public void envejecer(){
        edad++;
    }
    
    public void mostrarEstado(){
        System.out.println("\nId: " + idGallina + "\nEdad: " + edad + "\nHuevos puestos: " + huevosPuestos);
    }
}
