package Piscifactoria;

import Peces.IRio;
import Peces.Pez;
import Tanque.Tanque;

import java.util.ArrayList;
/**
 * La clase PiscRio representa una piscifactoria específica para peces de río.
 * Extiende la clase Piscifactoria e implementa la interfaz IRio.
 */
public class PiscRio extends Piscifactoria implements IRio {
    /**
     * Constructor de la clase PiscRio que crea una piscifactoria para peces de río con un tanque inicial.
     *
     * @param nombre Nombre de la piscifactoria.
     */
    public PiscRio(String nombre) {
        super(nombre);
        comidaActual = 25;
        comidaMaxima=25;
        capacidadMaxima=25;
        Tanque tanque = new Tanque<Pez>("Primer Tanque", capacidadMaxima);
        this.tanques.add(tanque);
    }

    /**
     * Constructor de la clase PiscRio con parámetros específicos.
     *
     * @param nombrePiscifactoria    Nombre de la piscifactoria.
     * @param comidaGeneralPiscifactoria Cantidad general de comida en la piscifactoria.
     * @param capacidadPiscifactoria Capacidad máxima de tanques en la piscifactoria.
     */
    public PiscRio(String nombrePiscifactoria, int comidaGeneralPiscifactoria, int capacidadPiscifactoria) {
        super(nombrePiscifactoria);
        this.comidaActual = comidaGeneralPiscifactoria;
        this.comidaMaxima = comidaGeneralPiscifactoria;
        this.capacidadMaxima = capacidadPiscifactoria;

    }




}
