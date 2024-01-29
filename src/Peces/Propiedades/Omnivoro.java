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
    private boolean probabilidadComer() {
        Random r = new Random();
        if (r.nextInt(1, 4) == 1) {
            return true;
        }
        return false;
    }

    @Override
    public void grow(Tanque tanque, Piscifactoria pisc) {
        if (!this.probabilidadComer()) {
            this.edad++;
        } else {
            super.grow(tanque, pisc);
        }
    }

    /**
     * Implementacion para que un pez Carnivoro coma.
     *
     * @param tanque El tanque en el que se encuentra el pez.
     * @param piscifactoria La piscifactoria a la que pertenece el tanque.
     */
    @Override
    public void comer(Tanque tanque, Piscifactoria piscifactoria) {
        Random random = new Random();
        int pecesMuertos = tanque.getPecesMuertos();
        if (!this.alimentado) { // Primero comprobar si esta alimentado

            if( pecesMuertos> 0) {
                this.alimentado = true;
                if (random.nextBoolean()) {
                    tanque.borrarMuerto();

                }
            } else {

                this.alimentado = true;
            }
        }
    }
}