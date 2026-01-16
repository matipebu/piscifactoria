package Almacen;

import Monedero.Monedero;
import Piscifactoria.Piscifactoria;
import Simulador.Simulador;
import SistemaRegistros.LogPisc;

import java.util.ArrayList;

public class AlmacenCentral {
    /**
     * Cantidad actual de comida en el almacén.
     */
    protected int comida;

    /**
     * Capacidad máxima de comida que puede almacenar el almacén.
     */
    protected int comidaMax;

    /**
     * Instancia única del AlmacenCentral (patrón Singleton).
     */
    private static AlmacenCentral instance;

    /**
     * Constructor privado de la clase AlmacenCentral.
     * Inicializa la cantidad de comida y su capacidad máxima.
     */
    public AlmacenCentral() {
        this.comida = 0;
        this.comidaMax= 200;
    }
/**
     * Obtiene la instancia del Almacen central.
     * @return la intancia del Almacen central , devolvera null si no esta creado
     */
    public static AlmacenCentral getInstance() {
         if (instance == null ) {
             instance = new AlmacenCentral();
         }
        return instance;   

    }
    public void distribuir(ArrayList<Piscifactoria> piscifactorias) {

        ArrayList<Piscifactoria> seleccionable = new ArrayList<>();

        for (Piscifactoria pisc : piscifactorias) {
            if (pisc.getComidaActual() != pisc.getComidaMaxima()) {
                seleccionable.add(pisc);
            }
        }
        if(!seleccionable.isEmpty()){
            int reparto = this.getComida() / seleccionable.size();

            for (Piscifactoria pisc : seleccionable) {
                if (pisc.getComidaMaxima() > (pisc.getComidaActual() + reparto)) {

                    setComida(this.getComida() - reparto);
                    pisc.setComidaActual(pisc.getComidaActual() + reparto);

                } else {

                    int necesaria = pisc.getComidaMaxima() - pisc.getComidaActual();
                    this.setComida(this.getComida() - necesaria);
                    pisc.setComidaActual(pisc.getComidaActual() +necesaria);

                }
            }
        }
    }

    /**
     * Mejora el almacén central aumentando su capacidad máxima y descontando monedas.
     */
    public void upgradeAlmacen(){
        if (!(100>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(100);
        }
        this.comidaMax += 50;
    }

    /**
     * Resta la comida indicada en la cantidad.
     * @param cantidad cantidad a restar en la comida.
     */
    public void restarComida(int cantidad){
        if(comida > 0){
            comida-=cantidad;
        }else{

            Simulador.logPisc.escribirEnArchivoErrores("Sin comida en el Almacen");
        }
    }

    /**.
     * Obtiene la cantidad de comida del almacén.
     * @return devuelve la comida del almacén.
     */
    public int getComida() {
        return comida;
    }



    /**
     * Establece la cantidad de comida.
     * @param comida la cantidad de comida en el almacén.
     */
    public void setComida(int comida) {
        this.comida = comida;
    }

    /**
     * Obtiene la cantidad de comida máxima.
     */
     public int getComidaMax() {
        return comidaMax;
    }

    /**
     * Establece la cantidad de comida máxima.
     */
    public void setComidaMax(int comidaMax) {
        this.comidaMax = comidaMax;
    }

}
