package Peces.Propiedades;

import Peces.Pez;
import Piscifactoria.Piscifactoria;
import Tanque.Tanque;
import propiedades.PecesDatos;

import java.util.Random;


public abstract class Omnivoro extends Pez {

    public Omnivoro(boolean sexo, PecesDatos datos, boolean maduro) {
        super(sexo, datos, maduro);
    }

    public Omnivoro(PecesDatos datos, boolean maduro) {
        super(datos, maduro);
    }
    public Omnivoro(PecesDatos datos) {
        super(datos, false);
        //TODO Auto-generated constructor stub
    }
    public Omnivoro(PecesDatos datos, int edad, boolean sexo, boolean vivo) {
        super(datos, edad, sexo, vivo);
    }

    /**
     * Implementacion para que un pez Omnivoro coma.
     *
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
                    // 50% de probabilidad de eliminar al pez muerto tras comer
                    tanque.borrarMuerto();
                }

            } else {
                // 25% de probabilidad de no consumir comida
                if (random.nextInt(4) == 0) {
                    this.alimentado = false;
                } else {
                    if (piscifactoria.getComidaActual()==0) {
                        System.out.println("no tienes suficiente comida");
                    }else{
                    this.alimentado = true;
                    piscifactoria.setComidaActual(piscifactoria.getComidaActual() - 1);}
                }
            }
        }
    }

}