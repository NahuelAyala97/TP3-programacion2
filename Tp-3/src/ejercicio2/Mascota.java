/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author PC
 */
public class Mascota {

    private String nombre;
    private String especie;
    private int edad = 0;

    public void setNombre(String nombre) {
        if (nombre != null) {
            this.nombre = nombre;
        }
    }

    public void setEspecie(String especie) {
        if (especie != null) {
            this.especie = especie;
        }
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        }
    }

    public void mostrarInfo() {
        System.out.println("\nNombre: " + nombre + "\nEspecie: " + especie + "\nEdad: " + edad);
    }

    public void cumplirAnios(int anio) {
        if (anio > 0) {
            edad += anio;
        }
    }

}
