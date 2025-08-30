/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author PC
 */
public class Estudiante {

    private String nombre;
    private String apellido;
    private String curso;
    private double calificacion = 0;

    public void setNombre(String nombre) {
        if (nombre != null) {
            this.nombre = nombre;
        }
    }

    public void setApellido(String apellido) {
        if (nombre != null) {
            this.apellido = apellido;
        }
    }

    public void setCurso(String curso) {
        if (nombre != null) {
            this.curso = curso;
        }
    }
    
    public void mostrarInfo(){
        System.out.println("\nNombre: " + nombre + "\nApellido: " + apellido + "\nCurso: " + curso + "\nCalificación: " + calificacion);
    }

    public void subirCalificacion(double puntos) {
        if (puntos > 0) {
            this.calificacion += puntos;
        }else{
            System.out.println("Ingrese un valor válido.");
        }
    }

    public void bajarCalificacion(double puntos) {
        if (this.calificacion > 0 && puntos > 0) {
            this.calificacion -= puntos;
        }else if(this.calificacion <0){
            System.out.println("No se puede disminuir, el estudiante tiene calificación 0.");
        }else{
            System.out.println("Ingrese un valor válido.");
        }
    }
}
