package Peces;

import Peces.Propiedades.CarnivoroActivo;
import Peces.Propiedades.CarnivoroVoraz;

import propiedades.AlmacenPropiedades;
import propiedades.PecesDatos;
import propiedades.PecesProps;

public class Corvina extends CarnivoroActivo implements IRio{


    public Corvina() {
        super(AlmacenPropiedades.PERCA_EUROPEA);

    }
    public Corvina(int edad, boolean sexo, boolean estaVivo) {
        super(AlmacenPropiedades.CORVINA, edad, sexo, estaVivo);
    }
    public static void showIctio(){
    PecesDatos pez= AlmacenPropiedades.PERCA_EUROPEA;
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
