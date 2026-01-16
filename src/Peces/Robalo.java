package Peces;

import Peces.Propiedades.Carnivoro;
import propiedades.AlmacenPropiedades;
import propiedades.PecesDatos;
import propiedades.PecesProps;

public class Robalo extends Carnivoro implements IMar{

    public Robalo() {
        super(AlmacenPropiedades.ROBALO);
        //TODO Auto-generated constructor stub
    }
    public Robalo(int edad, boolean sexo, boolean estaVivo) {
        super(AlmacenPropiedades.ROBALO, edad, sexo, estaVivo);
    }
    public static void showIctio(){
    PecesDatos pez= AlmacenPropiedades.ROBALO; 
      System.out.println("Nombre: " + pez.getNombre());
      System.out.println("Nombre Cientifico: " + pez.getCientifico());
      System.out.println("Madurez: " + pez.getMadurez());
      System.out.println("Tipo: " + pez.getTipo());
      System.out.println("Coste Compra: " + pez.getCoste());
      System.out.println("Huevos: " + pez.getHuevos());
      System.out.println("Ciclo: " + pez.getCiclo());
      System.out.println("Monedas Venta: " + pez.getMonedas());
      System.out.println("Optimo: " + pez.getOptimo());
      System.out.println("Tipo Piscifactoria: " + pez.getPiscifactoria());
      for (PecesProps propi : pez.getPropiedades()) {
        System.out.print("Propiedad: " + propi.getValue());
      }
    }

}
