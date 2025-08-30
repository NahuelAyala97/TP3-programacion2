/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 * 
 * @author PC
 */
public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo != null) {
            this.titulo = titulo;
        }
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor != null) {
            this.autor = autor;
        }
    }

    public int getanioPublicacion() {
        return anioPublicacion;
    }

    public void setanioPublicacion(int anioPublicacion) {
        if (anioPublicacion <= 2025){
            this.anioPublicacion = anioPublicacion;     
        }else{
            System.out.println("El año no puede ser mayor al actual.");
        }
    } 
}
