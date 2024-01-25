package Simulador;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import Almacen.AlmacenCentral;
import Monedero.Monedero;
import Peces.*;
import Piscifactoria.PiscRio;
import Piscifactoria.PiscMar;

import Piscifactoria.Piscifactoria;
import SistemaRegistros.LogPisc;
import SistemaRegistros.TransPisc;
import Stats.Stats;
import Tanque.Tanque;
import estadisticas.Estadisticas;
// Por hacer
// Almacen Central
// Reproducirse
// Compra p.
// Estados
// Javadoc : Atributos, Clases

public class Simulador {
  // public Estadisticas estadisticas = new Estadisticas( );

  public int dias;
  public int numeroPiscifactorias;
  public String nombreEmpresa;
  public  boolean creado=false;
  public String nombrePiscifactoria;
  private Estadisticas stats = Stats.getStats();

  private ArrayList<Piscifactoria> piscifactorias = new ArrayList<Piscifactoria>();
  public ArrayList<Tanque<? extends Pez>> tanques;
  public ArrayList<Pez> peces = new ArrayList<Pez>();
  public Scanner newScan = new Scanner(System.in);

  public Simulador(int dias) {
    this.dias = dias;
    
  }

  public static void main(String[] args) {
    Simulador simulador = new Simulador(0);

    simulador.init();
    simulador.menu();

  }

  /**
   * Inicializa el simulador y permite al usuario ingresar el nombre de la empresa
   * y la primera piscifactoría.
   */
  public void init() {
    Scanner scanner = new Scanner(System.in);
    try {

      LogPisc.getInstance().crearArchivoErrores();

    Monedero monedero = Monedero.getInstance();
    System.out.print("Escribe el nombre de la entidad/empresa/partida: ");
    this.nombreEmpresa = scanner.nextLine();
    LogPisc.getInstance().setNombreArchivo(this.nombreEmpresa);
    TransPisc.getInstance().setNombreArchivo(this.nombreEmpresa);
    TransPisc.getInstance().escribirEnArchivo("Inicio de la simulación" + this.nombreEmpresa+" : ");
    TransPisc.getInstance().escribirEnArchivo("==================Dinero==================");
    TransPisc.getInstance().escribirEnArchivo("Dinero : "+monedero.getMonedas()+ "monedas");
    TransPisc.getInstance().escribirEnArchivo("==================Peces==================");
    TransPisc.getInstance().escribirEnArchivo("Río : ");
    TransPisc.getInstance().escribirEnArchivo("- Tilapia del nilo");
    TransPisc.getInstance().escribirEnArchivo("- Lucio del norte");
    TransPisc.getInstance().escribirEnArchivo("- Corvina");
    TransPisc.getInstance().escribirEnArchivo("- Salmon Chinook");
    TransPisc.getInstance().escribirEnArchivo("- Pejerrey");
    TransPisc.getInstance().escribirEnArchivo("-------------------------------------");
    TransPisc.getInstance().escribirEnArchivo("Mar : ");
    TransPisc.getInstance().escribirEnArchivo("- Lenguado Europeo");
    TransPisc.getInstance().escribirEnArchivo("- Caballa");
    TransPisc.getInstance().escribirEnArchivo("- Robalo");
    TransPisc.getInstance().escribirEnArchivo("- Lubina Europea");
    TransPisc.getInstance().escribirEnArchivo("- Besugo");
    TransPisc.getInstance().escribirEnArchivo("-------------------------------------");
    TransPisc.getInstance().escribirEnArchivo("Dobles: ");
    TransPisc.getInstance().escribirEnArchivo("- Lubina rallada");
    TransPisc.getInstance().escribirEnArchivo("- Salmon atlantico");
    TransPisc.getInstance().escribirEnArchivo("====================================");



    System.out.print("Por favor, ingrese el nombre de la piscifactoría:");
    String nombrePiscifactoria = scanner.nextLine();
    TransPisc.getInstance().escribirEnArchivo("Piscifactoría inicial: "+ nombrePiscifactoria);
    LogPisc.getInstance().escribirEnArchivo("Piscifactoría inicial: "+ nombrePiscifactoria);


    PiscRio inicial = new PiscRio(nombrePiscifactoria);
    piscifactorias.add(inicial);
    } catch (Exception e) {
      // Capturar cualquier excepción y escribir en el archivo de errores
      LogPisc.getInstance().escribirEnArchivoErrores("Error durante la inicialización: " + e.getMessage());
    }
  }

  /**
   * Opciones del usuario.
   */
  public void menu() {

    int seleccion = 0;
    do {
          Scanner scanner = new Scanner(System.in);
        try {
          System.out.println("=========Menu=========");
          System.out.println("1. Estado general");
          System.out.println("2. Estado piscifactoria");
          System.out.println("3. Estado tanques");
          System.out.println("4. Informes");
          System.out.println("5. Ictiopedia");
          System.out.println("6. Pasar dia");
          System.out.println("7. Comprar comida");
          System.out.println("8. Comprar peces");
          System.out.println("9. Vender peces");
          System.out.println("10. Limpiar tanques");
          System.out.println("11. Vaciar tanque");
          System.out.println("12. Mejorar");
          System.out.println("13. Pasar varios dias");
          System.out.println("14. Salir");
          System.out.print("Selecciona una opcion: ");
          seleccion = newScan.nextInt();
        } catch (java.util.InputMismatchException e) {
        // Captura la excepción si el usuario ingresa un valor no entero
          LogPisc.getInstance().escribirEnArchivoErrores("Error: Se esperaba un número entero.");
          scanner.nextLine(); // Limpiar el buffer del scanner
          continue;
        }
          switch (seleccion) {
              case 1:
                  this.showGeneralStatus();
                  break;
              case 2:
                  this.showSpecificStatus();
                  break;
              case 3:
                  this.showTankStatus();
                  break;
              case 4:
                showStats();
                  break;
              case 5:
                  this.showIctio();
                  break;
              case 6:
                  this.nextDay();
                  break;
              case 7:
                  this.AddComidaFin();
                  break;
              case 8:
                  this.addFish();
                  break;
              case 9:
                  this.sell();
                  break;
              case 10:
                  this.cleanTank();
                  break;
              case 11:
                  this.emptyTank();
                  break;
              case 12:
                  this.upgrade();
                  break;
              case 13:
                System.out.print("Cuantos dias avance:");
                int valor = newScan.nextInt();
                for (int i = 0; i <= valor; i++) {
                    nextDay();

                }
                  break;
              case 14:
                this.saveAndExit();
                break;
              case 98:
                    addFish98();
                  break;
              case 99:
                System.out.println("1000 monedas mas");
                    Monedero.getInstance().setMonedas(Monedero.getInstance().getMonedas()+1000);
                    int monedasAct = Monedero.getInstance().getMonedas();
                    TransPisc.getInstance().escribirEnArchivo("Añadidas 1000 monedas mediante la opción oculta. Monedas actuales, "+ monedasAct + ".");
                    LogPisc.getInstance().escribirEnArchivo("Añadidas monedas mediante la opción oculta.");
                  break;
          }
      } while (seleccion != 14);
  }

  /**
   * Muestra un menú para seleccionar una piscifactoría.
   */
  public void menuPisc() {
    System.out.println("Seleccione una opcion: ");
    System.out.println("--------------------------- Piscifactorías ---------------------------");
    System.out.println("[Peces vivos / Peces totales / Espacio total]");
    getDatosPisc();
    System.out.println("0-Cancelar");

  }

  /**
   * Metodo para seleccionar pez a añadir
   * @param pisc piscifactoria en la que se añadira el pez seleccionado
   * @return devuelve null si no se usa escoge ningún Pez
   */
  public Pez menuSelPez(Piscifactoria pisc){
    int sel;
    if (pisc instanceof IRio){
      System.out.println("1.Tilapia del Nilo");
      System.out.println("2.Lucio del norte");
      System.out.println("3.PercaEuropea");
      System.out.println("4.Salmon Chinook ");
      System.out.println("5.Pejerrey");
    } else {
      System.out.println("6.Lenguado Europeo");
      System.out.println("7.Caballa");
      System.out.println("8.Robalo");
      System.out.println("9.Lubina Rayada");
      System.out.println("10.Besugo");
    }
    System.out.println("11.Lubina Europea");
    System.out.println("12. Salmon atlantico");


    System.out.print("Selecciona un Pez para comprar: ");
    sel = newScan.nextInt();
    switch (sel){
      case 1:
        return new TilapiaNi();
      case 2:
        return  new LucioNor();

      case 3:
        return new Corvina();

      case 4:
        return new SalmonCh();

      case 5:
        return new Pejerrey();

      case 6:
        return new LenguadoEu();

      case 7:
        return new Caballa();

      case 8:
        return new Robalo();
      case 9:
        return new LubinaEu();

      case 10:
        return new Besugo();

      case 11:
        return new LubinaRa();

      case 12:
        return new SalmonAt();

    }

      return null;
  }

  /**
   * Metodo para añadir peces en la opcion oculta
   * @param pisc Piscifactoria en que se añaden los peces
   * @return
   */
  public Pez menuSelPez98(Piscifactoria pisc){
    Random ran = new Random();
    int sel;
    if (pisc instanceof IRio){
      System.out.println("1.Tilapia del Nilo");
      System.out.println("2.Lucio del norte");
      System.out.println("3.Corvina");
      System.out.println("4.Salmon Chinook ");
      System.out.println("5.Pejerrey");
    } else {
      System.out.println("6.Lenguado Europeo");
      System.out.println("7.Caballa");
      System.out.println("8.Robalo");
      System.out.println("9.Lubina Europea");
      System.out.println("10.Besugo");
    }
    System.out.println("11.Lubina Rayada");
    System.out.println("12. Salmon atlantico");

    if(pisc instanceof IRio){
      sel= ran.nextInt(1,5);
    }else {
      sel=ran.nextInt(6,7);
    }
  
    switch (sel){
      case 1:
        return new TilapiaNi();
      case 2:
        return  new LucioNor();

      case 3:
        return new Corvina();

      case 4:
        return new SalmonCh();

      case 5:
        return new Pejerrey();

      case 6:
        return new LenguadoEu();

      case 7:
        return new Caballa();

      case 8:
        return new Robalo();
      case 9:
        return new LubinaEu();

      case 10:
        return new Besugo();

      case 11:
        return new LubinaRa();

      case 12:
        return new SalmonAt();

    }

    return null;
  }

  /**
   * Obtiene los datos de las piscifactorías y los muestra en el menú.
   */
  public void getDatosPisc() {
    int indice = 1;
    for (Piscifactoria piscifactoria : piscifactorias) {
      System.out.println(indice + ".- " + piscifactoria.getNombre() + "[" + piscifactoria.getVivosTotales() + "/"
          + piscifactoria.getPecesTotales() + "/" + piscifactoria.getEspacioTotal() + "]");
      System.out.println("Comida de la piscifactoria "+ piscifactoria.getNombre()+ ": " + piscifactoria.getComidaActual());
      indice++;

    }

  }

  /**
   * Permite al usuario seleccionar una piscifactoría.
   *
   * @return El índice de la piscifactoría seleccionada.
   */

  public int selectPisc() {
    Scanner scanner = new Scanner(System.in);
    menuPisc();
    System.out.print("Seleccione una piscifactoría (0-" + (piscifactorias.size()) + "): ");
    int selPisc = scanner.nextInt();
    if (selPisc > 0) {
      return selPisc;
    } else {
      return 0;
    }
  }

  /**
   * Permite al usuario seleccionar un tanque de una piscifactoría.
   *
   * @return El índice del tanque seleccionado.
   */
  public int selectTank() {
    int valor = selectPisc() - 1;
    Scanner scanner = new Scanner(System.in);
    int indice = 0;

    for (Piscifactoria piscifactoria : piscifactorias) {
      if (indice == valor) {
        System.out.println();
        piscifactoria.showTankStatus();
      }
      indice++;
    }
    System.out.print("Selecciona el indice de un tanque: ");
    int seleccion = scanner.nextInt();
    return seleccion;
  }

  /**
   * Muestra el estado general de las piscifactorías, incluyendo sus nombres,
   * estadísticas y monedas.
   */
  public void showGeneralStatus() {
      getDatosPisc();
    System.out.println("Dias: " + this.dias);
    System.out.println("Monedas: " + Monedero.getInstance().getMonedas());

    if (!this.creado) {
      System.out.println("No dispone de Almacen Central");
    } else {
      System.out.println("Almacen con " + AlmacenCentral.getInstance().getComida() + "/" + AlmacenCentral.getInstance().getComidaMax()
          + " de comida, esta al " + (AlmacenCentral.getInstance().getComida() / AlmacenCentral.getInstance().getComidaMax())* 100 + "%");
    }
  }

  /**
   * Muestra el estado específico de una piscifactoría seleccionada.
   */
  public void showSpecificStatus() {
    int indice = 0;
    int valor = selectPisc() - 1;
    if(valor<1 || valor>this.piscifactorias.size()){
      this.piscifactorias.get(valor).showStatus();
    }

  }

  /**
   * Muestra el estado de los tanques de una piscifactoría seleccionada.
   */
  public void showTankStatus() {
    int tanqueMostrar = selectTank() - 1;
    int indice = 0;
    for (Piscifactoria piscifactoria : piscifactorias) {
      if (indice == tanqueMostrar) {
        piscifactoria.showFishStatus(tanqueMostrar);
      }
    }
  }

  /**
   * Mostrar estadisticas
   */
  public void showStats() {
    this.stats.mostrar();

  }

  /**
   * Llamar a los datos de un pez en concreto
   */
  public void showIctio() {
    int sel;
    System.out.println("1.Tilapia del Nilo");
    System.out.println("2.Lucio del norte");
    System.out.println("3.Corvina");
    System.out.println("4.Salmon Chinook ");
    System.out.println("5.Pejerrey");
    System.out.println("6.Lenguado Europeo");
    System.out.println("7.Caballa");
    System.out.println("8.Robalo");
    System.out.println("9.Lubimna Rayada");
    System.out.println("10.Lubina Europea");
    System.out.println("11. Salmon atlantico");
    System.out.println("12.Besugo");
    System.out.print("Selecciona un Pez: ");
    sel = newScan.nextInt();
    newScan.nextLine();
    switch (sel) {
      case 1:
        TilapiaNi.showIctio();
        break;
      case 2:
        LucioNor.showIctio();
        break;
      case 3:
        Corvina.showIctio();
        break;
      case 4:
        SalmonCh.showIctio();
        break;
      case 5:
        Pejerrey.showIctio();
        break;
      case 6:
        LenguadoEu.showIctio();
        break;
      case 7:
        Caballa.showIctio();
        break;
      case 8:
        Robalo.showIctio();
        break;
      case 9:
        LubinaRa.showIctio();
        break;
      case 10:
        LubinaEu.showIctio();
        break;
      case 11:
        SalmonAt.showIctio();
        break;
      case 12:
        Besugo.showIctio();
        break;
      

      default:
        break;
    }
  }

  /**
   * Pasar un dia
   */
  public void nextDay() {
    for (Piscifactoria pisc: piscifactorias){
      pisc.nextDay();

      TransPisc.getInstance().escribirEnArchivo("Fin del día" + this.dias);
      LogPisc.getInstance().escribirEnArchivo("Fin del día" + this.dias);
      int rio = 0;
      int mar = 0;
      if (pisc.rioOmar() == "rio"){
       rio++;

      }else {
        mar++;
      }
      TransPisc.getInstance().escribirEnArchivo("Peces actuales," + rio + "de rio "+ mar +" de mar");
    }
    this.dias++;
    TransPisc.getInstance().escribirEnArchivo("-----------------------------");
    TransPisc.getInstance().escribirEnArchivo(">>>Inicio del dia "+ dias);

  }



  /**
   * metodo comprar comida
   * @param piscifactoria piscifatoria en la que añadir comida
   */
  public void addFood(Piscifactoria piscifactoria) {
    System.out.println("-----------------Comprar Comida-----------------");
    System.out.println("1. 5 de comida");
    System.out.println("2. 10 de comida");
    System.out.println("3. 25 de comida");
    System.out.println("4. Llenar");
    System.out.print("Seleccione una opcion: ");
    int seleccion = newScan.nextInt();
    if (AlmacenCentral.getInstance() == null) {
      if (seleccion == 1) {
        if (piscifactoria.getComidaMaxima() - piscifactoria.getComidaActual() >= 5) {
          piscifactoria.setComidaActual(piscifactoria.getComidaActual() + 5);
          if (!(5>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(5);
            TransPisc.getInstance().escribirEnArchivo("5 de comida comprada por 5 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
            LogPisc.getInstance().escribirEnArchivo("5 de comida comprada por 5 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
          }
        } else {
          LogPisc.getInstance().escribirEnArchivoErrores("No tienes suficiente espacio");
        }
      } else if (seleccion == 2) {
        if (piscifactoria.getComidaMaxima() - piscifactoria.getComidaActual() >= 10) {
          piscifactoria.setComidaActual(piscifactoria.getComidaActual() + 10);
          if (!(10>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(10);
            TransPisc.getInstance().escribirEnArchivo("10 de comida comprada por 10 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
            LogPisc.getInstance().escribirEnArchivo("10 de comida comprada por 10 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
          }        }else{
          LogPisc.getInstance().escribirEnArchivoErrores("No tienes suficiente espacio");
        }
      } else if (seleccion == 3) {
        if (piscifactoria.getComidaMaxima() - piscifactoria.getComidaActual() >= 25) {
          piscifactoria.setComidaActual(piscifactoria.getComidaActual() + 25);
          if (!(20>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(20);
            TransPisc.getInstance().escribirEnArchivo("25 de comida comprada por 25 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
            LogPisc.getInstance().escribirEnArchivo("25 de comida comprada por 25 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
          }        }else{
          LogPisc.getInstance().escribirEnArchivoErrores("No tienes suficiente espacio");
        }
      } else if (seleccion == 4) {
        int valorAAumentar = piscifactoria.getComidaMaxima() - piscifactoria.getComidaActual();
        if(valorAAumentar == 0){
          System.out.println("Almacen lleno");
        }else {
          int cantVecesCompletas = valorAAumentar / 25;
          int cantidadIncompleta = valorAAumentar % 25;
          int totalDinero = 20 * cantVecesCompletas + cantidadIncompleta;
          int totalComida = 25 * cantVecesCompletas + cantidadIncompleta;
          piscifactoria.setComidaActual(piscifactoria.getComidaActual() + totalComida);
          if (!(totalDinero>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(totalDinero);
            TransPisc.getInstance().escribirEnArchivo(totalComida+"de comida comprada por "+totalDinero +" monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
            LogPisc.getInstance().escribirEnArchivo(totalComida+"de comida comprada por "+totalDinero +" monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
          }
        }
      }
      //En caso de Almacen
      } else{ 
        if(seleccion==1) {
          if (AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida() >= 5) {
            AlmacenCentral.getInstance().setComida(AlmacenCentral.getInstance().getComida() + 5);
            if (!(5>Monedero.getInstance().getMonedas())){
              Monedero.getInstance().comprar(5);
              TransPisc.getInstance().escribirEnArchivo("5 de comida comprada por 5 monedas. Se almacena en el almacén central.");
              LogPisc.getInstance().escribirEnArchivo("5 de comida comprada por 5 monedas. Se almacena en el almacén central.");
            }
          }else{
            LogPisc.getInstance().escribirEnArchivoErrores("No tienes suficiente espacio");
          }
        } else if (seleccion == 2) {
          if (AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida() >= 10) {
            AlmacenCentral.getInstance().setComida(AlmacenCentral.getInstance().getComida() + 10);
            if (!(10>Monedero.getInstance().getMonedas())){
              Monedero.getInstance().comprar(10);
              TransPisc.getInstance().escribirEnArchivo("10 de comida comprada por 10 monedas. Se almacena en el almacén central.");
              LogPisc.getInstance().escribirEnArchivo("10 de comida comprada por 10 monedas. Se almacena en el almacén central.");
            }
          }else{
            LogPisc.getInstance().escribirEnArchivoErrores("No tienes suficiente espacio");

          }
        } else if (seleccion==3) {
          if (AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida() >= 25) {
            AlmacenCentral.getInstance().setComida(AlmacenCentral.getInstance().getComida() + 25);
            if (!(20>Monedero.getInstance().getMonedas())){
              Monedero.getInstance().comprar(20);
              TransPisc.getInstance().escribirEnArchivo("20 de comida comprada por 20 monedas. Se almacena en el almacén central.");
              LogPisc.getInstance().escribirEnArchivo("20 de comida comprada por 20 monedas. Se almacena en el almacén central.");
            }
          }else{
            LogPisc.getInstance().escribirEnArchivoErrores("No tienes suficiente espacio");
          }
        } else if (seleccion ==4) {
          int valorAAumentar = AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida();
          if(valorAAumentar == 0){
            System.out.println("Almacen lleno");
          }else {
            int cantVecesCompletas = valorAAumentar / 25;
            int cantidadIncompleta = valorAAumentar % 25;
            int totalDinero = 20 * cantVecesCompletas + cantidadIncompleta;
            int totalComida = 25 * cantVecesCompletas + cantidadIncompleta;
            AlmacenCentral.getInstance().setComida(AlmacenCentral.getInstance().getComida() + totalComida);
            if (!(totalDinero>Monedero.getInstance().getMonedas())){
              Monedero.getInstance().comprar(totalDinero);
              TransPisc.getInstance().escribirEnArchivo(totalComida+" de comida comprada por " + totalDinero + " monedas. Se almacena en el almacén central.");
            }          }
        }
      for (Piscifactoria pisc : piscifactorias) {
        // Verificar si hay comida en el almacén y si la piscifactoria tiene espacio
        while (AlmacenCentral.getInstance().getComida() > 0 && pisc.getComidaMaxima() > pisc.getComidaActual()) {
          AlmacenCentral almacen = AlmacenCentral.getInstance();

          // Verificar si la piscifactoria puede aceptar al menos una unidad de comida
          if (pisc.getComidaMaxima() - pisc.getComidaActual() > 0) {
            almacen.setComida(almacen.getComida() - 1);
            pisc.setComidaActual(pisc.getComidaActual() + 1);
          } else {
            break;
          }
        }
      }
    }
  }

  public void AddComidaFin(){
    int valor = selectPisc() - 1;
    if(valor<1 || valor>piscifactorias.size()){
      addFood(piscifactorias.get(valor));
    }

  }
  public void addFish() {
    int valor = selectPisc() - 1;
    Piscifactoria pisc = piscifactorias.get(valor);
    pisc.anadirPez(menuSelPez(pisc));
  }
  public void addFish98() {
    int valor = selectPisc() - 1;
    if(valor<1 || valor>piscifactorias.size()){
      Piscifactoria pisc = piscifactorias.get(valor);
      for (int i = 0; i < 4; i++) {
        pisc.anadirPez98(menuSelPez98(pisc));
        TransPisc.getInstance().escribirEnArchivo("Añadidos peces mediante la opción oculta a la piscifactoría "+ pisc.getNombre() + ".");
        LogPisc.getInstance().escribirEnArchivo("Añadidos peces mediante la opción oculta a la piscifactoría "+ pisc.getNombre() + ".");
      }
    }
  }

  /**
   * Vende peces maduros en todas las piscifactorías.
   */
  public void sell() {
    int valor = selectPisc() - 1;
      this.piscifactorias.get(valor).sellFish();

    }


  /**
   * Limpia los tanques de la piscifactoría seleccionada eliminando los peces
   * muertos.
   */
  public void cleanTank() {
    int indice = 0;
    int valor = selectPisc() - 1;

    for (Piscifactoria piscifactoria : piscifactorias) {
      if (indice == valor) {
        for (Tanque tanque : tanques) {
          for (Pez pez : peces)
            if (pez.isVida() == false) {
              tanque.limpiarPeces();
              TransPisc.getInstance().escribirEnArchivo("Limpiado el tanque"+ tanque + "de la piscifactoría" + piscifactoria.getNombre());
              LogPisc.getInstance().escribirEnArchivo("Limpiado el tanque"+ tanque + "de la piscifactoría" + piscifactoria.getNombre());
            }
        }
      }
      indice++;
    }
  }

  /**
   * Vacía los tanques de la piscifactoría seleccionada eliminando todos los
   * peces.
   */

  public void emptyTank() {
    int indice = 0;
    int valor = selectPisc() - 1;

    for (Piscifactoria piscifactoria : piscifactorias) {
      if (indice == valor) {
        for (Tanque tanque : tanques) {
          for (Pez pez : peces)
            tanque.limpiarPeces();
          TransPisc.getInstance().escribirEnArchivo("Vaciado el tanque"+ tanque.nombre + "de la piscifactoría" + piscifactoria.getNombre());
          LogPisc.getInstance().escribirEnArchivo("Vaciado el tanque"+ tanque.nombre + "de la piscifactoría" + piscifactoria.getNombre());
        }
      }
      indice++;
    }
  }


  /**
   * Metodo mejorar la infraestructura de nuestro proyecto
   */
  public void upgrade() {
    String val2;
    String val3;


    System.out.println("1. Comprar edificios");
    System.out.println("2. Mejorar edificios");
    System.out.println("3. Cancelar");
    System.out.print("Seleccione una opcion: ");
    int sel1 = newScan.nextInt();
    newScan.nextLine(); // Consume the newline character after reading the integer

    switch (sel1) {
      case 1:
        System.out.println("a. Piscifactoría ");
        System.out.println("b. Almacén central");
        System.out.print("Selecciona una opcion: ");
         val2 = newScan.nextLine().trim();

        switch (val2) {
          case "a":
            System.out.print("Selecciona un nombre: ");
            String nombre = newScan.nextLine();
            System.out.println("1. Rio");
            System.out.println("2. Mar");
            System.out.print("Seleccione una opción para Piscifactoría (1/2): ");
            int habitatOption = newScan.nextInt();

            switch (habitatOption) {
              case 1:
                if (Monedero.getInstance().getMonedas() >= 500*piscifactorias.size()){
                  PiscRio psr = new PiscRio(nombre);
                  this.piscifactorias.add(psr);
                  if (!(500*piscifactorias.size()>Monedero.getInstance().getMonedas())){
                    Monedero.getInstance().comprar(500*piscifactorias.size());
                    TransPisc.getInstance().escribirEnArchivo("Comprada la piscifactoría de río "+nombre+" por 500 monedas.");
                    LogPisc.getInstance().escribirEnArchivo("Comprada la piscifactoría de río "+nombre+".");
                  }
                }else {
                  LogPisc.getInstance().escribirEnArchivoErrores("Dinero Insuficiente");
                }

                break;
              case 2:
                if (Monedero.getInstance().getMonedas() >= 2000*this.piscifactorias.size()) {
                  PiscMar psm = new PiscMar(nombre);
                  this.piscifactorias.add(psm);
                  if (!(2000*this.piscifactorias.size()>Monedero.getInstance().getMonedas())){
                    Monedero.getInstance().comprar(2000*this.piscifactorias.size());
                    TransPisc.getInstance().escribirEnArchivo("Comparada la piscifactoría de mar "+nombre+" por 2000 monedas.");
                    TransPisc.getInstance().escribirEnArchivo("Comparada la piscifactoría de mar "+nombre+" .");
                  }
                }else {
                  LogPisc.getInstance().escribirEnArchivoErrores("Dinero Insuficiente");
                }
                break;
              default:
                break;
            }

            break;

          case "b":
            if(!this.creado){
              if (Monedero.getInstance().getMonedas() >= 2000) {
              AlmacenCentral.getInstance();
                if (!(2000>Monedero.getInstance().getMonedas())){
                  Monedero.getInstance().comprar(2000);
                  TransPisc.getInstance().escribirEnArchivo("Comprado el almacén central.");
                  LogPisc.getInstance().escribirEnArchivo("Comprado el almacén central.");
                }
              this.creado=true;
              }
            }
            break;

          default:
            LogPisc.getInstance().escribirEnArchivoErrores("Opción no válida");
            break;
        }

        break;

      case 2:
        System.out.println("a. Piscifactoria");
        System.out.println("b. Almacén Central");
        System.out.print("Seleccione una opción: ");
        val3 = newScan.nextLine().trim();

        switch (val3) {
          case "a":
            System.out.println("i. Comprar tanque.");
            System.out.println("ii. Aumentar almacén de comida.");
            System.out.print("Seleccione una opción: ");
            String val4 = newScan.nextLine().trim();

            switch (val4) {
              case "i":

                int valor = selectPisc() - 1;

                if(valor<1 || valor>this.piscifactorias.size()){
                  this.piscifactorias.get(valor).addTank(this.piscifactorias.get(valor).obtenerCapacidadMaximaTanq());
                  int alltanks = piscifactorias.get(valor).getCantTanques();
                  alltanks++;
                  TransPisc.getInstance().escribirEnArchivo("Comprado un tanque número"+ alltanks +"de la piscifactoría"+ piscifactorias.get(valor).getNombre());
                  LogPisc.getInstance().escribirEnArchivo("Comprado un tanque para la piscifactoría"+ piscifactorias.get(valor).getNombre());

                }
                break;

              case "ii":
                int valor2 = selectPisc() - 1;
                if(valor2<1 || valor2>this.piscifactorias.size()){
                  this.piscifactorias.get(valor2).upgradeFood();
                  String nombre =  piscifactorias.get(valor2).getNombre();
                  int comidaMaxima = piscifactorias.get(valor2).getComidaMaxima();
                  int mejora = comidaMaxima + 25;

                  TransPisc.getInstance().escribirEnArchivo("Mejorada la piscifactoría "+ nombre +" aumentando su capacidad de comida hasta un total de "+mejora+" por 100 monedas");
                  LogPisc.getInstance().escribirEnArchivo("Mejorada la piscifactoría "+ nombre +" aumentando su capacidad de comida hasta un total de "+mejora+" por 100 monedas");
                }
                break;

              default:
                LogPisc.getInstance().escribirEnArchivoErrores("Opción no válida");
                break;
            }
            break;

          case "b":
            System.out.println("i. Aumentar Capacidad");
            System.out.print("Seleccione una opción: ");
            String val5 = newScan.nextLine().trim();
            switch (val5) {
              case "i":
                if(!this.creado){
                  System.out.println("Sin Almacen");
                }else{
                  AlmacenCentral.getInstance().upgradeAlmacen();
                }
                break;
              default:
                break;
            }
            break;

          default:
            LogPisc.getInstance().escribirEnArchivoErrores("Opción no válida");
            break;
        }
        break;

      default:
        LogPisc.getInstance().escribirEnArchivoErrores("Opción no válida");
        break;
    }
  }

  /**
   * Obtiene el nombre de la piscifactoría.
   *
   * @return El nombre de la piscifactoría.
   */
  public String getNombrePiscifactoria() {
    return nombrePiscifactoria;
  }

  /**
   * Establece el nombre de la piscifactoría.
   *
   * @param nombrePiscifactoria El nuevo nombre de la piscifactoría.
   */
  public void setNombrePiscifactoria(String nombrePiscifactoria) {
    this.nombrePiscifactoria = nombrePiscifactoria;
  }
  public void saveAndExit() {
    LogPisc.getInstance().escribirEnArchivo("Cierre de la partida");
    System.out.println("Partida cerrada");
    System.exit(0);
  }

}
