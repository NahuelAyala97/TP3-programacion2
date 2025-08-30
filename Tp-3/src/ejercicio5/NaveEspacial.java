/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5;

/**
 *
 * @author PC
 */
public class NaveEspacial {

    private String nombre;
    private double combustible;
    private boolean despegue;
    private double distanciaRecorrida;

    public void setNombre(String nombre) {
        if (nombre != null) {
            this.nombre = nombre;
        }
    }

    public void despegar(boolean despegue) {
        this.despegue = despegue;
    }

    public void recargarCombustible(int cantidadCombustible) {
        int cantidadMaxima = 1000;
        if (cantidadCombustible > 0) {
            if (combustible + cantidadCombustible <= cantidadMaxima) {
                combustible += cantidadCombustible;
                System.out.println("Se cargó " + cantidadCombustible + "L\nCombustible total: " + combustible + "L.");
            } else {
                double espacioDisponible = cantidadMaxima - combustible;
                combustible = cantidadMaxima;
                double sobrante = cantidadCombustible - espacioDisponible;
                System.out.println("Tanque lleno, se cargó: " + espacioDisponible + "L\nCombustible sobrante: " + sobrante + "L.");
            }
        }
    }

    public void avanzar(double distancia) {
        if (distancia > 0) {
            if (combustible >= distancia) {
                combustible -= distancia;
                distanciaRecorrida += distancia;
                System.out.println("Se avanzó " + distancia + "KM.");
            } else {
                System.out.println("Combustible insuficiente 1km = 1L de combustible. Faltan cargar: " + (distancia - combustible) + "L.");
            }
        }
    }

    public void mostrarEstado() {
        System.out.println("Estado nave espacial " + nombre + ":\nCombustible: " + combustible + "\nDespegue: " + despegue + "\nDistancia Recorrida: " + distanciaRecorrida);
    }

}
