/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author PC
 */
public class main {

    public static void main(String[] args) {
        Mascota mascota1 = new Mascota();
        
        mascota1.setNombre("Nala");
        mascota1.setEspecie("Labrador");
        mascota1.setEdad(1);
        
        mascota1.mostrarInfo();
        mascota1.cumplirAnios(2);
        mascota1.mostrarInfo();
    }
}
