/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author PC
 */
public class main {
     public static void main(String[] args) {
         Libro libro1 = new Libro();
         
         libro1.setTitulo("Harry Potter");
         libro1.setAutor("J.K.Rowling");
         
         libro1.setanioPublicacion(2028);
         libro1.setanioPublicacion(2000);
         
         System.out.println("Libro: \nNombre: " + libro1.getTitulo() + "\nAutor: " + libro1.getAutor() + "\nAño de Publicación: " + libro1.getanioPublicacion());
     }
}
