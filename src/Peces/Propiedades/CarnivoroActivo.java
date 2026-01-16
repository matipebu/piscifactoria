package Peces.Propiedades;

import java.util.Random;

import Peces.Pez;
import Piscifactoria.Piscifactoria;
import Tanque.Tanque;
import propiedades.PecesDatos;

public class CarnivoroActivo extends Pez{
  

    public CarnivoroActivo(boolean sexo, PecesDatos datos) {
        super(datos, sexo);
        //TODO Auto-generated constructor stub
    }
    public CarnivoroActivo(PecesDatos datos) {
        super(datos, false);
        //TODO Auto-generated constructor stub
    }

    public CarnivoroActivo(PecesDatos datos, int edad, boolean sexo, boolean vivo) {
        super(datos, edad, sexo, vivo);
    }

 /**
     * Implementacion para que un pez Activo y Carnivoro coma.
     * @param tanque El tanque en el que se encuentra el pez.
     * @param piscifactoria La piscifactoria a la que pertenece el tanque.
     */
 @Override
 public void comer(Tanque tanque, Piscifactoria piscifactoria) {
     Random random = new Random();
     int pecesMuertos = tanque.getPecesMuertos();

     if (!this.alimentado) { // Primero comprobar si está alimentado
         if (pecesMuertos > 0) {
             this.alimentado = true;
             if (random.nextBoolean()) {
                if (piscifactoria.getComidaActual()==0) {
                    System.out.println("no tienes suficiente comida");
                }else{
                 piscifactoria.setComidaActual(piscifactoria.getComidaActual() - 2);
                }
             } else {
                if (piscifactoria.getComidaActual()==0) {
                    System.out.println("no tienes suficiente comida");
                }else{                 piscifactoria.setComidaActual(piscifactoria.getComidaActual() - 1);}
             }
         } else {
            if (piscifactoria.getComidaActual()==0) {
                System.out.println("no tienes suficiente comida");
            }else{             piscifactoria.setComidaActual(piscifactoria.getComidaActual() - 1);
             this.alimentado = true;}
         }
     }
 }
}
