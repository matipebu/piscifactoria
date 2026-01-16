package Peces.Propiedades;


import java.util.Random;

import Peces.Pez;
import Piscifactoria.Piscifactoria;
import Tanque.Tanque;
import propiedades.AlmacenPropiedades;
import propiedades.PecesDatos;


public class Filtrador extends Pez {
    
    public Filtrador(boolean sexo, PecesDatos datos) {
        super(datos, sexo);
        //TODO Auto-generated constructor stub
    }
    public Filtrador(PecesDatos datos) {
        super(datos, false);
        //TODO Auto-generated constructor stub
    }
    public Filtrador(PecesDatos datos, int edad, boolean sexo, boolean vivo) {
        super(datos, edad, sexo, vivo);
    }

    private boolean alimentado;

    /**
     * Implementacion para que un pez Filtrador coma.
     * @param tanque El tanque en el que se encuentra el pez.
     * @param piscifactoria La piscifactoria a la que pertenece el tanque.
     */
    @Override
    public void comer(Tanque tanque, Piscifactoria piscifactoria) {
       Random random = new Random();
       boolean comer = random.nextBoolean();
       if(alimentado == false){
        if(comer){
            if (piscifactoria.getComidaActual()==0) {
                System.out.println("no tienes suficiente comida");
            }else{
            piscifactoria.setComidaActual(piscifactoria.getComidaActual()-1);
            alimentado=true;}
        } else{
            if (piscifactoria.getComidaActual()==0) {
                System.out.println("no tienes suficiente comida");
            }else{
            piscifactoria.setComidaActual(piscifactoria.getComidaActual());
            alimentado=true;
            }
        }
       }
    }
}
