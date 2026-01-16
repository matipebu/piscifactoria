package Piscifactoria;

import Peces.IMar;
import Peces.Pez;
import Tanque.Tanque;


/**
 * La clase PiscMar representa una piscifactoria específica para peces de mar.
 * Extiende la clase Piscifactoria e implementa la interfaz IMar.
 */
public class PiscMar extends Piscifactoria implements IMar{
    /**
     * Constructor de la clase PiscMar que crea una piscifactoria para peces de mar con un tanque inicial.
     *
     * @param nombre Nombre de la piscifactoria.
     */
    public PiscMar(String nombre) {
        super(nombre);
        comidaActual = 100;
        comidaMaxima=100;
        capacidadMaxima=100;
        Tanque tanque = new Tanque<Pez>("Primer Tanque", capacidadMaxima);
        this.tanques.add(tanque);
    }

    /**
     * Constructor de la clase PiscMar con parámetros específicos.
     *
     * @param nombrePiscifactoria    Nombre de la piscifactoria.
     * @param comidaGeneralPiscifactoria Cantidad general de comida en la piscifactoria.
     * @param capacidadPiscifactoria Capacidad máxima de tanques en la piscifactoria.
     */
    public PiscMar(String nombrePiscifactoria, int comidaGeneralPiscifactoria, int capacidadPiscifactoria) {
        super(nombrePiscifactoria);
        this.comidaActual = comidaGeneralPiscifactoria;
        this.comidaMaxima = comidaGeneralPiscifactoria;
        this.capacidadMaxima = capacidadPiscifactoria;

    }




}
