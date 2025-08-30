/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4;

/**
 *
 * @author PC
 */
public class main {

    public static void main(String[] args) {

        Gallina gallina1 = new Gallina();
        Gallina gallina2 = new Gallina();

        gallina1.setIdGallina(1);
        gallina2.setIdGallina(2);

        gallina1.mostrarEstado();
        gallina2.mostrarEstado();

        gallina1.ponerHuevo(6);
        gallina2.ponerHuevo(4);

        gallina1.envejecer();
        gallina2.envejecer();

        gallina1.mostrarEstado();
        gallina2.mostrarEstado();

        gallina1.ponerHuevo(3);
        gallina2.ponerHuevo(2);

        gallina1.envejecer();
        gallina2.envejecer();

        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
    }
}
