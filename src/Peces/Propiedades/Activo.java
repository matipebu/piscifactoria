package Peces.Propiedades;

import java.util.Random;

import Peces.Pez;
import Piscifactoria.Piscifactoria;
import Tanque.Tanque;
import propiedades.PecesDatos;

public class Activo extends Pez {
    public Activo(boolean sexo, PecesDatos datos) {
        
        super(datos, sexo);
        // TODO Auto-generated constructor stub
    }
    public Activo(PecesDatos datos) {
        super(datos, false);
        // TODO Auto-generated constructor stub
    }
    protected boolean alimentado;

    
    /**
     * Implementacion para que un pez Activo coma.
     * @param tanque El tanque en el que se encuentra el pez.
     * @param piscifactoria La piscifactoria a la que pertenece el tanque.
     */
    @Override
    public void comer(Tanque tanque, Piscifactoria piscifactoria) {
        Random random = new Random();
        int comida = piscifactoria.getComidaActual();
        if (alimentado == false) {
            if (piscifactoria.getComidaActual()==0) {
                System.out.println("no tienes suficiente comida");
            }else{
            comida--;
            }
            if (random.nextBoolean()) {
                if (piscifactoria.getComidaActual()==0) {
                    System.out.println("no tienes suficiente comida");
                }else{
                comida--;
                alimentado = true;
                }
            } else {
                alimentado = true;
            }
        }
    }

}
