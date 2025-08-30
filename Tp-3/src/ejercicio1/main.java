/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author PC
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Estudiante estudiante1 = new Estudiante();
        
        estudiante1.setNombre("Nahuel");
        estudiante1.setApellido("Ayala");
        estudiante1.setCurso("A");
        
        estudiante1.subirCalificacion(90);
        estudiante1.mostrarInfo();
        estudiante1.bajarCalificacion(20);
        estudiante1.mostrarInfo();
    }
    
}
