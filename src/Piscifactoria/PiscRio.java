package Piscifactoria;

import Peces.Besugo;
import Peces.IRio;
import Peces.Pez;
import Tanque.Tanque;

import java.util.ArrayList;

public class PiscRio extends Piscifactoria implements IRio {
    public PiscRio(String nombre) {
        super(nombre);
        comidaActual = 25;
        comidaMaxima=25;
        capacidadMaxima=25;
        Tanque tanque = new Tanque<Pez>("Primer Tanque", capacidadMaxima);
        this.tanques.add(tanque);
    }
    public PiscRio(String nombrePiscifactoria, int comidaGeneralPiscifactoria, int capacidadPiscifactoria) {
        super(nombrePiscifactoria);
        this.comidaActual = comidaGeneralPiscifactoria;
        this.comidaMaxima = comidaGeneralPiscifactoria;
        this.capacidadMaxima = capacidadPiscifactoria;

    }




}
