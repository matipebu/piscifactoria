package Peces;

import Peces.Propiedades.Carnivoro;
import Peces.Propiedades.Filtrador;
import propiedades.AlmacenPropiedades;
import propiedades.PecesDatos;
import propiedades.PecesProps;

public class LubinaRa extends Filtrador implements IMar{

   public LubinaRa() {
      super(AlmacenPropiedades.ARENQUE_ATLANTICO);

      //TODO Auto-generated constructor stub
   }

   public static void showIctio(){
    PecesDatos pez= AlmacenPropiedades.ARENQUE_ATLANTICO;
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
