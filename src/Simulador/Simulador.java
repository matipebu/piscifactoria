package Simulador;

import java.io.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Random;

import Almacen.AlmacenCentral;
import BD.Conexion;
import BD.DAOPedidos;
import BD.GeneradorBD;
import BD.Pedido;
import Helper.InputHelper;
import Monedero.Monedero;
import Peces.*;
import Piscifactoria.PiscRio;
import Piscifactoria.PiscMar;
import Piscifactoria.Piscifactoria;
import Rewards.Crear;
import Rewards.Eliminar;
import SistemaRegistros.LogPisc;
import SistemaRegistros.TransPisc;
import Stats.Stats;
import Tanque.Tanque;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import estadisticas.Estadisticas;
import propiedades.AlmacenPropiedades;

/**
 * Clase que representa el simulador del juego de piscifactorías.
 */
public class Simulador {

  /**
   * Número de días transcurridos en el simulador.
   */
  public int dias;

  /**
   * Número de piscifactorías en el simulador.
   */
  public int numeroPiscifactorias;

  /**
   * Nombre de la empresa o entidad del juego.
   */
  public String nombreEmpresa;

  /**
   * Indica si el simulador ha sido creado.
   */
  public boolean creado = false;

  /**
   * Nombre de la piscifactoría actual.
   */
  public String nombrePiscifactoria;

  /**
   * Instancia de las estadísticas.
   */
  public static Estadisticas stats = Stats.getStats();

  /**
   * Lista de piscifactorías en el simulador.
   */
  private ArrayList<Piscifactoria> piscifactorias = new ArrayList<Piscifactoria>();

  /**
   * Lista de tanques en el simulador.
   */
  public ArrayList<Tanque<? extends Pez>> tanques;

  /**
   * Lista de peces en el simulador.
   */
  public ArrayList<Pez> peces = new ArrayList<Pez>();

  /**
   * Lista de peces general en el simulador.
   */
  public ArrayList<Pez> listaPeces = new ArrayList<Pez>();


  /**
   * Instancia de LogPisc para el registro de eventos.
   */
  public static LogPisc logPisc;


  /**
   * Instancia de TransPisc para el registro de transacciones.
   */
  public static TransPisc transPisc;


  /**
   * Constructor de la clase Simulador.
   */
  public Simulador() {
  }

  /**
   * Método principal para iniciar el simulador.
   * @param args Argumentos de la línea de comandos.
   */
  public static void main(String[] args) {

      Simulador simulador = new Simulador();
      simulador.init();
      simulador.menu();


  }

  private static void crearTablasYCyP() {
    GeneradorBD.crearTablas();
    GeneradorBD.anadirClientes();
    GeneradorBD.anadirPeces();
  }

  /**
   * Inicializa el simulador y permite al usuario ingresar el nombre de la empresa
   * y la primera piscifactoría.
   */
  private void init() {
    try {

      File savesDirectory = new File("saves");
      stats = Stats.getStats();

      crearTablasYCyP();
      // Verificar si hay archivos en la carpeta "saves"
      if (savesDirectory.exists() && savesDirectory.listFiles().length > 0) {
        File[] files = savesDirectory.listFiles();
        System.out.println("--------------Partidas disponibles-------------");
        System.out.println("0. Nueva Partida");

        for (int ind = 0; ind < files.length; ind++) {
          System.out.println((ind + 1) + "." + files[ind].getName());
        }

        System.out.print("Escribe el número del archivo que quieres cargar: ");

        // Utilizar el método inputOption de InputHelper para obtener la opción del usuario
        int opcion = InputHelper.inputOption(0, files.length, "Por favor, introduce un valor válido.");

        if (opcion == 0) {
          crearGame();
        } else {
          String fileName = files[opcion - 1].getName();
          System.out.println("Cargando Partida ....");
          load(fileName);
          menu();
        }
      } else {
        crearGame();
      }
    } catch (Exception e) {
      // Capturar cualquier excepción y escribir en el archivo de errores
      logPisc.escribirEnArchivoErrores("Error durante la inicialización: " + e.getMessage());
    }
  }


  public void crearGame() {
    try{
      File savesDirectory = new File("saves");
      logPisc.crearArchivoErrores();

      Monedero monedero = Monedero.getInstance();

      System.out.print("Escribe el nombre de la entidad/empresa/partida: ");
      String nombre = InputHelper.inputOption();
      this.nombreEmpresa = nombre;

      transPisc = TransPisc.getInstance(nombre);
      logPisc = LogPisc.getInstance(nombre);
      transPisc.escribirEnArchivo("Inicio de la simulación" + nombre+" : ");
      transPisc.escribirEnArchivo("==================Dinero==================");
      transPisc.escribirEnArchivo("Dinero : "+monedero.getMonedas()+ "monedas");
      transPisc.escribirEnArchivo("==================Peces==================");
      transPisc.escribirEnArchivo("Río : ");
      transPisc.escribirEnArchivo("- Tilapia del nilo");
      transPisc.escribirEnArchivo("- Lucio del norte");
      transPisc.escribirEnArchivo("- Corvina");
      transPisc.escribirEnArchivo("- Salmon Chinook");
      transPisc.escribirEnArchivo("- Pejerrey");
      transPisc.escribirEnArchivo("-------------------------------------");
      transPisc.escribirEnArchivo("Mar : ");
      transPisc.escribirEnArchivo("- Lenguado Europeo");
      transPisc.escribirEnArchivo("- Caballa");
      transPisc.escribirEnArchivo("- Robalo");
      transPisc.escribirEnArchivo("- Arenque del Atlantico");
      transPisc.escribirEnArchivo("- Sargo");
      transPisc.escribirEnArchivo("-------------------------------------");
      transPisc.escribirEnArchivo("Dobles: ");
      transPisc.escribirEnArchivo("- Dorada");
      transPisc.escribirEnArchivo("- Salmon atlantico");
      transPisc.escribirEnArchivo("====================================");



      System.out.print("Por favor, ingrese el nombre de la piscifactoría:");
      String nombrePiscifactoria = InputHelper.inputOption();
      transPisc.escribirEnArchivo("Piscifactoría inicial: " + nombrePiscifactoria);
      logPisc.escribirEnArchivo("Piscifactoría inicial: " + nombrePiscifactoria);


      PiscRio inicial = new PiscRio(nombrePiscifactoria);
      piscifactorias.add(inicial);

      if (!savesDirectory.exists()) {
        savesDirectory.mkdirs();
      }

      String nombreArchivo = "saves/" + this.nombreEmpresa + ".save";
      File partidaFile = new File(nombreArchivo);
      if (!partidaFile.exists()) {
        partidaFile.createNewFile();
        logPisc.escribirEnArchivo("Se ha creado el archivo de la partida: " + nombreArchivo);
      }
      guardar();
    } catch (IOException e){
      logPisc.escribirEnArchivoErrores("Excepcion");
    }

  }

  /**
   * Opciones del usuario.
   */
  public void menu() {

    int seleccion = 0;
    do {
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
        System.out.println("13. Reclamar");
        System.out.println("14. Pasar varios dias");
        System.out.println("15. Enviar Pedidos");
        System.out.println("16. Salir");
        System.out.print("Selecciona una opcion: ");

        // Utilizar inputOption de InputHelper para obtener la opción del usuario
        seleccion = InputHelper.inputIntOption();

      } catch (java.util.InputMismatchException e) {
        // Captura la excepción si el usuario ingresa un valor no entero
        logPisc.escribirEnArchivoErrores("Error: Se esperaba un número entero.");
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
          AlmacenCentral.getInstance().distribuir(piscifactorias);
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
          existenciasRecompensa();
          break;
        case 14:
          System.out.print("Cuantos dias avance:");
          int valor = InputHelper.inputIntOption();
          for (int i = 0; i <= valor; i++) {
            nextDay();
          }
          break;
        case 15:
          enviarPedido();
          break;
        case 16:
          this.saveAndExit();
          break;
        case 95:
          borrarPedidos();
          break;
        case 96:
          listarPedidos();
          break;
        case 97:
          Crear.addAlmacen("A");
          Crear.addAlmacen("B");
          Crear.addAlmacen("C");
          Crear.addAlmacen("D");
          Crear.darComida(1);
          Crear.darComida(2);
          Crear.darComida(3);
          Crear.darComida(4);
          Crear.darComida(5);
          Crear.darMonedas(1);
          Crear.darMonedas(2);
          Crear.darMonedas(3);
          Crear.darMonedas(4);
          Crear.darMonedas(5);
          Crear.addPisci("A", "m");
          Crear.addPisci("B", "m");
          Crear.addPisci("A", "r");
          Crear.addPisci("B", "r");
          Crear.addTanque("m");
          Crear.addTanque("r");
          break;
        case 98:
          addFish98();
          break;
        case 99:
          System.out.println("1000 monedas mas");
          Monedero.getInstance().setMonedas(Monedero.getInstance().getMonedas() + 1000);
          int monedasAct = Monedero.getInstance().getMonedas();
          transPisc.escribirEnArchivo("Añadidas 1000 monedas mediante la opción oculta. Monedas actuales, " + monedasAct + ".");
          logPisc.escribirEnArchivo("Añadidas monedas mediante la opción oculta.");
          break;
      }
    } while (seleccion != 15);

  }

  public void addPedido() {
    try {

        // Generar un id de cliente aleatorio entre el mínimo y máximo existente en la tabla
        int idCliente = generarIdAleatorio(1, 10);

        // Generar un id de pez aleatorio entre el mínimo y máximo existente en la tabla
        int idPez = generarIdAleatorio(1, 12);

        // Generar una cantidad enviada aleatoria entre 10 y 50
        int cantidadSolicitada = generarCantidadAleatoria(10, 50);
        int numRef = generarNumeroReferencia();
        // Crear un nuevo pedido con los valores aleatorios generados
        Pedido pedido = new Pedido(numRef, idCliente, idPez, cantidadSolicitada, 0);

        // Añadir el pedido a la base de datos
        DAOPedidos.añadirPedido(pedido); // Pasar la conexión al método
        System.out.println("Tenemos pedidos, a facturar se ha dicho");
        transPisc.escribirEnArchivo("Generado pedido con referencia "+ numRef);
        logPisc.escribirEnArchivo("Generado pedido con referencia "+ numRef);
    } catch (Exception e) {
        e.printStackTrace();
    }
}

  // Método para generar un id aleatorio entre un mínimo y un máximo
  private static int generarIdAleatorio(int minimo, int maximo) {
    Random random = new Random();
    return random.nextInt(maximo - minimo + 1) + minimo;
  }

  // Método para generar una cantidad aleatoria entre un mínimo y un máximo
  private static int generarCantidadAleatoria(int minimo, int maximo) {
    Random random = new Random();
    return random.nextInt(maximo - minimo + 1) + minimo;
  }

  // Método para generar un número de referencia único para el pedido
private static int generarNumeroReferencia() {
    int maximoIdPedido = DAOPedidos.obtenerMaximoIdPedido(); // Utilizar el método estático de DAOPedidos
    return maximoIdPedido + 1;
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
  public Pez menuSelPez(Piscifactoria pisc) {
    int sel;

    if (pisc instanceof IRio) {
      System.out.println("1.Tilapia del Nilo");
      System.out.println("2.Lucio del norte");
      System.out.println("3.PercaEuropea");
      System.out.println("4.Salmon Chinook ");
      System.out.println("5.Pejerrey");
    } else {
      System.out.println("6.Lenguado Europeo");
      System.out.println("7.Caballa");
      System.out.println("8.Robalo");
      System.out.println("9.Arenque del Atlantico");
      System.out.println("10.Sargo");
    }

    System.out.println("11. Dorada");
    System.out.println("12. Salmon atlantico");

    // Utilizar inputOption de InputHelper para obtener la selección del usuario
    sel = InputHelper.inputOption(1, 12, "Por favor, selecciona un número válido.");

    switch (sel) {
      case 1:
        return new TilapiaNi();
      case 2:
        return new LucioNor();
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
        return new Arenque();
      case 10:
        return new Sargo();
      case 11:
        return new Dorada();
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
      System.out.println("9.Arenque del Atlántico");
      System.out.println("10.Sargo");
    }
    System.out.println("11.Dorada");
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
        return new Dorada();

      case 10:
        return new Sargo();

      case 11:
        return new Arenque();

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
    menuPisc();
    System.out.print("Seleccione una piscifactoría (0-" + (piscifactorias.size()) + "): ");
    int selPisc = InputHelper.inputOption(0, piscifactorias.size(), "Por favor, selecciona un número válido.");

    return selPisc;
  }

  /**
   * Permite al usuario seleccionar un tanque de una piscifactoría.
   *
   * @return El índice del tanque seleccionado.
   */
  public int selectTank() {
    int valor = selectPisc() - 1;

    int indice = 0;
    for (Piscifactoria piscifactoria : piscifactorias) {
      if (indice == valor) {
        System.out.println();
        piscifactoria.showTankStatus();
      }
      indice++;
    }
    System.out.print("Selecciona el indice de un tanque: ");
    int seleccion = InputHelper.inputOption(1, Integer.MAX_VALUE, "Por favor, selecciona un índice válido.");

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
    System.out.println("1.Tilapia del Nilo");
    System.out.println("2.Lucio del norte");
    System.out.println("3.Corvina");
    System.out.println("4.Salmon Chinook ");
    System.out.println("5.Pejerrey");
    System.out.println("6.Lenguado Europeo");
    System.out.println("7.Caballa");
    System.out.println("8.Robalo");
    System.out.println("9.Arenque del Atlántico");
    System.out.println("10.Dorada");
    System.out.println("11. Salmon atlantico");
    System.out.println("12.Sargo");

    // Utilizar inputOption de InputHelper para obtener la selección del usuario
    System.out.print("Selecciona un Pez: ");
    int sel = InputHelper.inputOption(1, 12, "Por favor, selecciona un número válido.");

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
        Arenque.showIctio();
        break;
      case 10:
        Dorada.showIctio();
        break;
      case 11:
        SalmonAt.showIctio();
        break;
      case 12:
        Sargo.showIctio();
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

      transPisc.escribirEnArchivo("Fin del día" + this.dias);
      logPisc.escribirEnArchivo("Fin del día" + this.dias);
      int rio = 0;
      int mar = 0;
      if (pisc.rioOmar() == "rio"){
        rio++;

      }else {
        mar++;
      }
      transPisc.escribirEnArchivo("Peces actuales," + rio + "de rio "+ mar +" de mar");
    }
    guardar();
    this.dias++;
    if (dias % 10 == 0 && dias != 0) {
      addPedido();
    }
    transPisc.escribirEnArchivo("-----------------------------");
    transPisc.escribirEnArchivo(">>>Inicio del dia "+ dias);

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

    int seleccion = InputHelper.inputOption(1, 4, "Seleccione una opción válida.");

    if (AlmacenCentral.getInstance() == null) {
      if (seleccion == 1) {
        if (piscifactoria.getComidaMaxima() - piscifactoria.getComidaActual() >= 5) {
          piscifactoria.setComidaActual(piscifactoria.getComidaActual() + 5);
          if (!(5>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(5);
            transPisc.escribirEnArchivo("5 de comida comprada por 5 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
            logPisc.escribirEnArchivo("5 de comida comprada por 5 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
          }
        } else {
          logPisc.escribirEnArchivoErrores("No tienes suficiente espacio");
        }
      } else if (seleccion == 2) {
        if (piscifactoria.getComidaMaxima() - piscifactoria.getComidaActual() >= 10) {
          piscifactoria.setComidaActual(piscifactoria.getComidaActual() + 10);
          if (!(10>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(10);
            transPisc.escribirEnArchivo("10 de comida comprada por 10 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
            logPisc.escribirEnArchivo("10 de comida comprada por 10 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
          }        }else{
          logPisc.escribirEnArchivoErrores("No tienes suficiente espacio");
        }
      } else if (seleccion == 3) {
        if (piscifactoria.getComidaMaxima() - piscifactoria.getComidaActual() >= 25) {
          piscifactoria.setComidaActual(piscifactoria.getComidaActual() + 25);
          if (!(20>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(20);
            transPisc.escribirEnArchivo("25 de comida comprada por 25 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
            logPisc.escribirEnArchivo("25 de comida comprada por 25 monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
          }        }else{
          logPisc.escribirEnArchivoErrores("No tienes suficiente espacio");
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
            transPisc.escribirEnArchivo(totalComida+"de comida comprada por "+totalDinero +" monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
            logPisc.escribirEnArchivo(totalComida+"de comida comprada por "+totalDinero +" monedas. Se almacena en la piscifactoría "+ piscifactoria.getNombre());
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
            transPisc.escribirEnArchivo("5 de comida comprada por 5 monedas. Se almacena en el almacén central.");
            logPisc.escribirEnArchivo("5 de comida comprada por 5 monedas. Se almacena en el almacén central.");
          }
        }else{
          logPisc.escribirEnArchivoErrores("No tienes suficiente espacio");
        }
      } else if (seleccion == 2) {
        if (AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida() >= 10) {
          AlmacenCentral.getInstance().setComida(AlmacenCentral.getInstance().getComida() + 10);
          if (!(10>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(10);
            transPisc.escribirEnArchivo("10 de comida comprada por 10 monedas. Se almacena en el almacén central.");
            logPisc.escribirEnArchivo("10 de comida comprada por 10 monedas. Se almacena en el almacén central.");
          }
        }else{
          logPisc.escribirEnArchivoErrores("No tienes suficiente espacio");

        }
      } else if (seleccion==3) {
        if (AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida() >= 25) {
          AlmacenCentral.getInstance().setComida(AlmacenCentral.getInstance().getComida() + 25);
          if (!(20>Monedero.getInstance().getMonedas())){
            Monedero.getInstance().comprar(20);
            transPisc.escribirEnArchivo("20 de comida comprada por 20 monedas. Se almacena en el almacén central.");
            logPisc.escribirEnArchivo("20 de comida comprada por 20 monedas. Se almacena en el almacén central.");
          }
        }else{
          logPisc.escribirEnArchivoErrores("No tienes suficiente espacio");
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
            transPisc.escribirEnArchivo(totalComida+" de comida comprada por " + totalDinero + " monedas. Se almacena en el almacén central.");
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

  /**
   * Añade comida a una piscifactoría seleccionada por el usuario.
   */
  public void AddComidaFin(){
    int valor = selectPisc() - 1;
    if(valor<1 || valor>piscifactorias.size()){
      addFood(piscifactorias.get(valor));
    }

  }

  /**
   * Permite al usuario seleccionar una piscifactoría y añadir un pez a la misma.
   */
  public void addFish() {
    int valor = selectPisc() - 1;
    Piscifactoria pisc = piscifactorias.get(valor);
    pisc.anadirPez(menuSelPez(pisc));
  }

  /**
   * Permite al usuario seleccionar una piscifactoría y añadir cuatro peces mediante la opción oculta.
   * Además, registra la acción en los archivos de transacciones y eventos.
   */
  public void addFish98() {
    int valor = selectPisc() - 1;
    if(valor<1 || valor>piscifactorias.size()){
      Piscifactoria pisc = piscifactorias.get(valor);
        pisc.anadirPez98(menuSelPez98(pisc));
        transPisc.escribirEnArchivo("Añadidos peces mediante la opción oculta a la piscifactoría "+ pisc.getNombre() + ".");
        logPisc.escribirEnArchivo("Añadidos peces mediante la opción oculta a la piscifactoría "+ pisc.getNombre() + ".");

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
              transPisc.escribirEnArchivo("Limpiado el tanque"+ tanque + "de la piscifactoría" + piscifactoria.getNombre());
              logPisc.escribirEnArchivo("Limpiado el tanque"+ tanque + "de la piscifactoría" + piscifactoria.getNombre());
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
          transPisc.escribirEnArchivo("Vaciado el tanque"+ tanque.nombre + "de la piscifactoría" + piscifactoria.getNombre());
          logPisc.escribirEnArchivo("Vaciado el tanque"+ tanque.nombre + "de la piscifactoría" + piscifactoria.getNombre());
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

    try {
      System.out.println("1. Comprar edificios");
      System.out.println("2. Mejorar edificios");
      System.out.println("3. Cancelar");
      System.out.print("Seleccione una opcion: ");
      int sel1 = InputHelper.inputOption(1, 3, "Seleccione una opción válida.");

      switch (sel1) {
        case 1:
          System.out.println("a. Piscifactoría ");
          System.out.println("b. Almacén central");
          System.out.print("Selecciona una opcion: ");
          val2 = InputHelper.inputOption();

          switch (val2) {
            case "a":
              System.out.print("Selecciona un nombre: ");
              String nombre = InputHelper.inputOption();
              System.out.println("1. Rio");
              System.out.println("2. Mar");
              System.out.print("Seleccione una opción para Piscifactoría (1/2): ");
              int habitatOption = InputHelper.inputOption(1, 2);

              switch (habitatOption) {
                case 1:
                  if (Monedero.getInstance().getMonedas() >= 500 * piscifactorias.size()) {
                    PiscRio psr = new PiscRio(nombre);
                    this.piscifactorias.add(psr);
                    if (!(500 * piscifactorias.size() > Monedero.getInstance().getMonedas())) {
                      Monedero.getInstance().comprar(500 * piscifactorias.size());
                      transPisc.escribirEnArchivo("Comprada la piscifactoría de río " + nombre + " por 500 monedas.");
                      logPisc.escribirEnArchivo("Comprada la piscifactoría de río " + nombre + ".");
                    }
                  } else {
                    logPisc.escribirEnArchivoErrores("Dinero Insuficiente");
                  }
                  break;
                case 2:
                  if (Monedero.getInstance().getMonedas() >= 2000 * this.piscifactorias.size()) {
                    PiscMar psm = new PiscMar(nombre);
                    this.piscifactorias.add(psm);
                    if (!(2000 * this.piscifactorias.size() > Monedero.getInstance().getMonedas())) {
                      Monedero.getInstance().comprar(2000 * this.piscifactorias.size());
                      transPisc.escribirEnArchivo("Comparada la piscifactoría de mar " + nombre + " por 2000 monedas.");
                      transPisc.escribirEnArchivo("Comparada la piscifactoría de mar " + nombre + " .");
                    }
                  } else {
                    logPisc.escribirEnArchivoErrores("Dinero Insuficiente");
                  }
                  break;
                default:
                  break;
              }
              break;

            case "b":
              if (!this.creado) {
                if (Monedero.getInstance().getMonedas() >= 2000) {
                  AlmacenCentral.getInstance();
                  if (!(2000 > Monedero.getInstance().getMonedas())) {
                    Monedero.getInstance().comprar(2000);
                    AlmacenCentral.getInstance().distribuir(piscifactorias);
                    transPisc.escribirEnArchivo("Comprado el almacén central.");
                    logPisc.escribirEnArchivo("Comprado el almacén central.");
                  }
                  this.creado = true;
                }
              }
              break;

            default:
              logPisc.escribirEnArchivoErrores("Opción no válida");
              break;
          }
          break;

        case 2:
          System.out.println("a. Piscifactoria");
          System.out.println("b. Almacén Central");
          System.out.print("Seleccione una opción: ");
          val3 = InputHelper.inputOption();

          switch (val3) {
            case "a":
              System.out.println("i. Comprar tanque.");
              System.out.println("ii. Aumentar almacén de comida.");
              System.out.print("Seleccione una opción: ");
              String val4 = InputHelper.inputOption();

              switch (val4) {
                case "i":
                  int valor = selectPisc() - 1;

                  if (valor < 1 || valor > this.piscifactorias.size()) {
                    this.piscifactorias.get(valor).addTank(this.piscifactorias.get(valor).obtenerCapacidadMaximaTanq());
                    int alltanks = piscifactorias.get(valor).getCantTanques();
                    alltanks++;
                    transPisc.escribirEnArchivo("Comprado un tanque número" + alltanks + "de la piscifactoría" + piscifactorias.get(valor).getNombre());
                    logPisc.escribirEnArchivo("Comprado un tanque para la piscifactoría" + piscifactorias.get(valor).getNombre());

                  }
                  break;

                case "ii":
                  int valor2 = selectPisc() - 1;
                  if (valor2 < 1 || valor2 > this.piscifactorias.size()) {
                    this.piscifactorias.get(valor2).upgradeFood();
                    String nombre = piscifactorias.get(valor2).getNombre();
                    int comidaMaxima = piscifactorias.get(valor2).getComidaMaxima();
                    int mejora = comidaMaxima + 25;

                    transPisc.escribirEnArchivo("Mejorada la piscifactoría " + nombre + " aumentando su capacidad de comida hasta un total de " + mejora + " por 100 monedas");
                    logPisc.escribirEnArchivo("Mejorada la piscifactoría " + nombre + " aumentando su capacidad de comida hasta un total de " + mejora + " por 100 monedas");
                  }
                  break;

                default:
                  logPisc.escribirEnArchivoErrores("Opción no válida");
                  break;
              }
              break;

            case "b":
              System.out.println("i. Aumentar Capacidad");
              System.out.print("Seleccione una opción: ");
              String val5 = InputHelper.inputOption();
              switch (val5) {
                case "i":
                  if (!this.creado) {
                    System.out.println("Sin Almacen");
                  } else {
                    AlmacenCentral.getInstance().upgradeAlmacen();
                  }
                  break;
                default:
                  break;
              }
              break;

            default:
              logPisc.escribirEnArchivoErrores("Opción no válida");
              break;
          }
          break;

        default:
          logPisc.escribirEnArchivoErrores("Opción no válida");
          break;
      }
    } catch (InputMismatchException e) {
      logPisc.escribirEnArchivoErrores("Error: Se esperaba un valor numérico.");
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

  /**
   *Guarda la partida y la cierra.
   */
  public void saveAndExit() {
    guardar();
    System.out.println("Save");
    logPisc.escribirEnArchivo("Cierre de la partida");
    System.out.println("Partida cerrada");
    DAOPedidos.cerrarStatement();
    Conexion.close();
    System.exit(0);
     

  }

  /**
   * Verifica la existencia de archivos de recompensas y muestra los resultados.
   * Se crean valores booleanos en un array para cada tipo de recompensa,
   * indicando si el archivo correspondiente existe o no.
   * Luego, se muestra el estado de las recompensas en la consola.
   */
  public void existenciasRecompensa() {

    boolean[] recompensas = new boolean[20];

    recompensas[0] = new File("recompensas/almacen_a.xml").exists();
    recompensas[1] = new File("recompensas/almacen_b.xml").exists();
    recompensas[2] = new File("recompensas/almacen_c.xml").exists();
    recompensas[3] = new File("recompensas/almacen_d.xml").exists();
    recompensas[4] = new File("recompensas/comida_1.xml").exists();
    recompensas[5] = new File("recompensas/comida_2.xml").exists();
    recompensas[6] = new File("recompensas/comida_3.xml").exists();
    recompensas[7] = new File("recompensas/comida_4.xml").exists();
    recompensas[8] = new File("recompensas/comida_5.xml").exists();
    recompensas[9] = new File("recompensas/monedas_1.xml").exists();
    recompensas[10] = new File("recompensas/monedas_2.xml").exists();
    recompensas[11] = new File("recompensas/monedas_3.xml").exists();
    recompensas[12] = new File("recompensas/monedas_4.xml").exists();
    recompensas[13] = new File("recompensas/monedas_5.xml").exists();
    recompensas[14] = new File("recompensas/pisci_m_a.xml").exists();
    recompensas[15] = new File("recompensas/pisci_m_b.xml").exists();
    recompensas[16] = new File("recompensas/pisci_r_a.xml").exists();
    recompensas[17] = new File("recompensas/pisci_r_b.xml").exists();
    recompensas[18] = new File("recompensas/tanque_m.xml").exists();
    recompensas[19] = new File("recompensas/tanque_r.xml").exists();

    mostrar(recompensas);

  }

  /**
   * Muestra el estado de las recompensas en la consola y proporciona opciones para reclamar cada recompensa.
   * @param recompensas Un array de booleanos que indica la existencia de cada tipo de recompensa.
   */
  public void mostrar(boolean[] recompensas) {

    String almacenA = "x";
    String almacenB = "x";
    String almacenC = "x";
    String almacenD = "x";

    String PiscMA = "x";
    String PiscMB = "x";

    String PiscRA = "x";
    String PiscRB = "x";

    almacenA = (recompensas[0]) ? "A" : almacenA;
    almacenB = (recompensas[1]) ? "B" : almacenB;
    almacenC = (recompensas[2]) ? "C" : almacenC;
    almacenD = (recompensas[3]) ? "D" : almacenD;

    PiscMA = (recompensas[14]) ? "A" : PiscMA;
    PiscMB = (recompensas[15]) ? "B" : PiscMB;

    PiscRA = (recompensas[16]) ? "A" : PiscRA;
    PiscRB = (recompensas[17]) ? "B" : PiscRB;

    if (almacenA.contains("x") || almacenB.contains("x") || almacenC.contains("x") || almacenD.contains("x")) {
      System.out.println("Faltan partes de almacén central: " + almacenA + almacenB + almacenC + almacenD);
    } else {
      System.out.println("1. Reclamar almacén " + almacenA + almacenB + almacenC + almacenD + ":");
    }
    System.out.print((recompensas[4]) ? "2. Reclamar comida I\n" : "");
    System.out.print((recompensas[5]) ? "3. Reclamar comida II\n" : "");
    System.out.print((recompensas[6]) ? "4. Reclamar comida III\n" : "");
    System.out.print((recompensas[7]) ? "5. Reclamar comida IV\n" : "");
    System.out.print((recompensas[8]) ? "6. Reclamar comida V\n" : "");
    System.out.print((recompensas[9]) ? "7. Reclamar monedas I\n" : "");
    System.out.print((recompensas[10]) ? "8. Reclamar monedas II\n" : "");
    System.out.print((recompensas[11]) ? "9. Reclamar monedas III\n" : "");
    System.out.print((recompensas[12]) ? "10. Reclamar monedas IV\n" : "");
    System.out.print((recompensas[13]) ? "11. Reclamar monedas V" : "");
    if (PiscMA.contains("x") || PiscMB.contains("x")) {
      System.out.println("Faltan partes de la piscifactoría marina: " + PiscMA + PiscMB);
    } else {
      System.out.println("12. Reclamar piscifactoría de mar " + PiscMA + PiscMB + ":");
    }
    if (PiscRA.contains("x") || PiscRB.contains("x")) {
      System.out.println("Faltan partes de la piscifactoria fluvial: " + PiscRA + PiscRB);
    } else {
      System.out.println("13. Reclamar piscifactoría de río " + PiscRA + PiscRB + ":");
    }
    System.out.println((recompensas[18]) ? "14. Reclamar tanque de mar" : "");
    System.out.println((recompensas[19]) ? "15. Reclamar tanque de río" : "");
    System.out.println("\n 0. Salir");

    seleccionarOpcion(recompensas);

  }

  /**
   * Permite al usuario seleccionar una Piscifactoría de río de la lista actual y la devuelve.
   * Se asume que la lista de piscifactorías (this.piscifactorias) está previamente inicializada.
   * @return Una instancia de la clase PiscRio seleccionada por el usuario.
   */
  public PiscRio selectPiscRio() {
    selectPisc();
    PiscRio pisc = null;
    int eleccion = InputHelper.inputOption(1, this.piscifactorias.size());
    pisc = (PiscRio) this.piscifactorias.get(eleccion - 1);
    return pisc;
  }

  /**
   * Permite al usuario seleccionar una Piscifactoría marina de la lista actual y la devuelve.
   * Se asume que la lista de piscifactorías (this.piscifactorias) está previamente inicializada.
   * @return Una instancia de la clase PiscMar seleccionada por el usuario.
   */
  public PiscMar selectPiscMar() {
    selectPisc();
    PiscMar pisc = null;
    int eleccion = InputHelper.inputOption(1, piscifactorias.size());
    pisc = (PiscMar) piscifactorias.get(eleccion - 1);
    return pisc;
  }


  /**
   * Permite al usuario seleccionar una opción para reclamar una recompensa específica.
   * @param recompensas Un array de booleanos que indica la existencia de cada tipo de recompensa.
   */
  public void seleccionarOpcion(boolean[] recompensas) {

    boolean control = true;
    int opcion;

    do {
      System.out.print("Selecciona una opción: ");
      opcion = InputHelper.inputOption(0, 15);

      switch (opcion) {
        case 0:
          menu();
          break;
        case 1:
          if (Eliminar.obtenerDatos("recompensas/almacen_a.xml") >= 1 && Eliminar.obtenerDatos("recompensas/almacen_b.xml") >= 1 && Eliminar.obtenerDatos("recompensas/almacen_c.xml") >= 1 && Eliminar.obtenerDatos("recompensas/almacen_d.xml") >= 1) {
            System.out.println("Reclamando almacén...");
            if (AlmacenCentral.getInstance() == null) {
              Eliminar.dismnuirRecompensas("recompensas/almacen_a.xml");
              Eliminar.dismnuirRecompensas("recompensas/almacen_b.xml");
              Eliminar.dismnuirRecompensas("recompensas/almacen_c.xml");
              Eliminar.dismnuirRecompensas("recompensas/almacen_d.xml");
              Eliminar.obtenerDatos("recompensas/almacen_a.xml");
              if (Eliminar.obtenerDatos("recompensas/almacen_a.xml") < 1) {
                Eliminar.borrarXML("recompensas/almacen_a.xml");
                logPisc.escribirEnArchivoErrores("Recompensa almacen_a usada.");
                transPisc.escribirEnArchivo("Recompensa almacen_a usada.");
              }
              if (Eliminar.obtenerDatos("recompensas/almacen_b.xml") < 1) {
                Eliminar.borrarXML("recompensas/almacen_b.xml");
                logPisc.escribirEnArchivoErrores("Recompensa almacen_b usada.");
                transPisc.escribirEnArchivo("Recompensa almacen_b usada.");
              }
              if (Eliminar.obtenerDatos("recompensas/almacen_c.xml") < 1) {
                Eliminar.borrarXML("recompensas/almacen_c.xml");
                logPisc.escribirEnArchivoErrores("Recompensa almacen_c usada.");
                transPisc.escribirEnArchivo("Recompensa almacen_c usada.");
              }
              if (Eliminar.obtenerDatos("recompensas/almacen_d.xml") < 1) {
                Eliminar.borrarXML("recompensas/almacen_d.xml");
                logPisc.escribirEnArchivoErrores("Recompensa almacen_d usada.");
                transPisc.escribirEnArchivo("Recompensa almacen_d usada.");
              }

            } else {
              System.out.println("Ya tienes el almacén central");
            }
          }
          control = false;
          break;
        case 2:
          if (Eliminar.obtenerDatos("recompensas/comida_1.xml") >= 1) {
            System.out.println("Reclamando comida I...");
            int restante1 = AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida();
            if (restante1 < 50) {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + restante1));
            } else {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + 50));
            }
            Eliminar.dismnuirRecompensas("recompensas/comida_1.xml");
            if (Eliminar.obtenerDatos("recompensas/comida_1.xml") < 1) {
              Eliminar.borrarXML("recompensas/comida_1.xml");

            }
            logPisc.escribirEnArchivoErrores("Recompensa comida I usada.");
            transPisc.escribirEnArchivo("Recompensa comida I usada.");
          }
          control = false;
          break;
        case 3:
          if (Eliminar.obtenerDatos("recompensas/comida_2.xml") >= 1) {
            System.out.println("Reclamando comida II...");
            int restante2 = AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida();
            if (restante2 < 100) {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + restante2));
            } else {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + 100));
            }
            Eliminar.dismnuirRecompensas("recompensas/comida_2.xml");
            if (Eliminar.obtenerDatos("recompensas/comida_2.xml") < 1) {
              Eliminar.borrarXML("recompensas/comida_2.xml");
            }
            logPisc.escribirEnArchivoErrores("Recompensa comida II usada.");
            transPisc.escribirEnArchivo("Recompensa comida II usada.");
          }
          control = false;
          break;
        case 4:
          if (Eliminar.obtenerDatos("recompensas/comida_3.xml") >= 1) {
            System.out.println("Reclamando comida III...");
            int restante2 = AlmacenCentral.getInstance().getComidaMax() -  AlmacenCentral.getInstance().getComida();
            if (restante2 < 100) {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + restante2));
            } else {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + 250));
            }
            Eliminar.dismnuirRecompensas("recompensas/comida_3.xml");
            if (Eliminar.obtenerDatos("recompensas/comida_3.xml") < 1) {
              Eliminar.borrarXML("recompensas/comida_3.xml");
            }
            logPisc.escribirEnArchivoErrores("Recompensa comida III usada.");
            transPisc.escribirEnArchivo("Recompensa comida III usada.");
          }
          control = false;
          break;
        case 5:
          if (Eliminar.obtenerDatos("recompensas/comida_4.xml") >= 1) {
            System.out.println("Reclamando comida IV...");
            int restante2 = AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida();
            if (restante2 < 100) {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + restante2));
            } else {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + 500));
            }
            Eliminar.dismnuirRecompensas("recompensas/comida_4.xml");
            if (Eliminar.obtenerDatos("recompensas/comida_4.xml") < 1) {
              Eliminar.borrarXML("recompensas/comida_4.xml");
            }
            logPisc.escribirEnArchivoErrores("Recompensa comida IV usada.");
            transPisc.escribirEnArchivo("Recompensa comida IV usada.");
          }
          control = false;
          break;
        case 6:
          if (Eliminar.obtenerDatos("recompensas/comida_5.xml") >= 1) {
            System.out.println("Reclamando comida V...");
            int restante2 = AlmacenCentral.getInstance().getComidaMax() - AlmacenCentral.getInstance().getComida();
            if (restante2 < 100) {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + restante2));
            } else {
              AlmacenCentral.getInstance().setComida((AlmacenCentral.getInstance().getComida() + 1000));
            }
            Eliminar.dismnuirRecompensas("recompensas/comida_5.xml");
            if (Eliminar.obtenerDatos("recompensas/comida_5.xml") < 1) {
              Eliminar.borrarXML("recompensas/comida_5.xml");
            }
            logPisc.escribirEnArchivoErrores("Recompensa comida V usada.");
            transPisc.escribirEnArchivo("Recompensa comida V usada.");
          }
          control = false;
          break;
        case 7:
          if (Eliminar.obtenerDatos("recompensas/monedas_1.xml") >= 1) {
            System.out.println("Reclamando monedas I...");
            Monedero.getInstance().setMonedas(Monedero.getInstance().getMonedas() +100);
          }
          Eliminar.dismnuirRecompensas("recompensas/monedas_1.xml");
          if (Eliminar.obtenerDatos("recompensas/monedas_1.xml") < 1) {
            Eliminar.borrarXML("recompensas/monedas_1.xml");
          }
          control = false;
          break;
        case 8:
          if (Eliminar.obtenerDatos("recompensas/monedas_2.xml") >= 1) {
            System.out.println("Reclamando monedas II...");
            Monedero.getInstance().setMonedas(Monedero.getInstance().getMonedas() +300);
            logPisc.escribirEnArchivoErrores("Recompensa monedas_2 usada.");
            transPisc.escribirEnArchivo("Recompensa monedas_2 usada.");
          }
          Eliminar.dismnuirRecompensas("recompensas/monedas_2.xml");
          if (Eliminar.obtenerDatos("recompensas/monedas_2.xml") < 1) {
            Eliminar.borrarXML("recompensas/monedas_2.xml");
            logPisc.escribirEnArchivoErrores("Recompensa monedas_2 usada.");
            transPisc.escribirEnArchivo("Recompensa monedas_2 usada.");
          }
          control = false;
          break;
        case 9:
          if (Eliminar.obtenerDatos("recompensas/monedas_3.xml") >= 1) {
            System.out.println("Reclamando monedas III...");
            Monedero.getInstance().setMonedas(Monedero.getInstance().getMonedas() +500);
          }
          Eliminar.dismnuirRecompensas("recompensas/monedas_3.xml");
          if (Eliminar.obtenerDatos("recompensas/monedas_3.xml") < 1) {
            Eliminar.borrarXML("recompensas/monedas_3.xml");
            logPisc.escribirEnArchivoErrores("Recompensa monedas III usada.");
            transPisc.escribirEnArchivo("Recompensa monedas III usada.");
          }
          control = false;
          break;
        case 10:
          if (Eliminar.obtenerDatos("recompensas/monedas_4.xml") >= 1) {
            System.out.println("Reclamando monedas IV...");
            Monedero.getInstance().setMonedas(Monedero.getInstance().getMonedas() +750);
          }
          Eliminar.dismnuirRecompensas("recompensas/monedas_4.xml");
          if (Eliminar.obtenerDatos("recompensas/monedas_4.xml") < 1) {
            Eliminar.borrarXML("recompensas/monedas_4.xml");
            logPisc.escribirEnArchivoErrores("Recompensa monedas IV usada.");
            transPisc.escribirEnArchivo("Recompensa monedas IV usada.");
          }
          control = false;
          break;
        case 11:
          if (Eliminar.obtenerDatos("recompensas/monedas_5.xml") >= 1) {
            System.out.println("Reclamando monedas V...");
            Monedero.getInstance().setMonedas(Monedero.getInstance().getMonedas() +1000);
          }
          Eliminar.dismnuirRecompensas("recompensas/monedas_5.xml");
          if (Eliminar.obtenerDatos("recompensas/monedas_5.xml") < 1) {
            Eliminar.borrarXML("recompensas/monedas_5.xml");
            logPisc.escribirEnArchivoErrores("Recompensa monedas V usada.");
            transPisc.escribirEnArchivo("Recompensa monedas V usada.");

          }
          control = false;
          break;
        case 12:
          if (Eliminar.obtenerDatos("recompensas/pisci_m_a.xml") >= 1 && Eliminar.obtenerDatos("recompensas/pisci_m_b.xml") >= 1) {
            System.out.println("Reclamando piscifactoría de mar...");
            System.out.print("Nombre de la Piscifactoria: ");
            String nombrePiscMar = InputHelper.inputOption();
            piscifactorias.add(new PiscMar(nombrePiscMar));
          }
          Eliminar.dismnuirRecompensas("recompensas/pisci_m_a.xml");
          Eliminar.dismnuirRecompensas("recompensas/pisci_m_b.xml");
          if (Eliminar.obtenerDatos("recompensas/pisci_m_a.xml") < 1) {
            Eliminar.borrarXML("recompensas/pisci_m_a.xml");
            logPisc.escribirEnArchivoErrores("Recompensa pisci_m_a usada.");
            transPisc.escribirEnArchivo("Recompensa pisci_m_a usada.");
          }
          if (Eliminar.obtenerDatos("recompensas/pisci_m_b.xml") < 1) {
            Eliminar.borrarXML("recompensas/pisci_m_b.xml");
            logPisc.escribirEnArchivoErrores("Recompensa pisci_m_b usada.");
            transPisc.escribirEnArchivo("Recompensa pisci_m_b usada.");
          }
          control = false;
          break;
        case 13:
          if (Eliminar.obtenerDatos("recompensas/pisci_r_a.xml") >= 1 && Eliminar.obtenerDatos("recompensas/pisci_r_b.xml") >= 1) {
            System.out.println("Reclamando piscifactoría de río...");
            System.out.print("Nombre de la Piscifactoria: ");
            String nombrePiscMar = InputHelper.inputOption();
            piscifactorias.add(new PiscMar(nombrePiscMar));
          }
          Eliminar.dismnuirRecompensas("recompensas/pisci_r_a.xml");
          Eliminar.dismnuirRecompensas("recompensas/pisci_r_b.xml");
          if (Eliminar.obtenerDatos("recompensas/pisci_r_a.xml") < 1) {
            Eliminar.borrarXML("recompensas/pisci_r_a.xml");
            logPisc.escribirEnArchivoErrores("Recompensa pisci_r_a usada.");
            transPisc.escribirEnArchivo("Recompensa pisci_r_a usada.");
          }
          if (Eliminar.obtenerDatos("recompensas/pisci_r_b.xml") < 1) {
            Eliminar.borrarXML("recompensas/pisci_r_b.xml");
            logPisc.escribirEnArchivoErrores("Recompensa pisci_r_b usada.");
            transPisc.escribirEnArchivo("Recompensa pisci_r_b usada.");
          }
          control = false;
          break;
        case 14:
          if (Eliminar.obtenerDatos("recompensas/tanque_m.xml") >= 1) {
            System.out.println("Reclamando tanque de mar...");

            PiscMar eleccionMarina = selectPiscMar();
            if (eleccionMarina.getCantTanques() < 10) {
              eleccionMarina.addTank(100);
            }
            logPisc.escribirEnArchivoErrores("Recompensa tanque_m usada.");
            transPisc.escribirEnArchivo("Recompensa tanque_m usada.");
          }
          Eliminar.dismnuirRecompensas("recompensas/tanque_m.xml");
          if (Eliminar.obtenerDatos("recompensas/tanque_m.xml") < 1) {
            Eliminar.borrarXML("recompensas/tanque_m.xml");
            logPisc.escribirEnArchivoErrores("Recompensa tanque_m usada.");
            transPisc.escribirEnArchivo("Recompensa tanque_m usada.");
          }
          control = false;
          break;
        case 15:
          if (Eliminar.obtenerDatos("recompensas/tanque_r.xml") >= 1) {
            System.out.println("Reclamando tanque de río...");

            PiscRio eleccionMarina = selectPiscRio();
            if (eleccionMarina.getCantTanques() < 10) {
              eleccionMarina.addTank(25);
            }
            logPisc.escribirEnArchivoErrores("Recompensa tanque_r usada.");
            transPisc.escribirEnArchivo("Recompensa tanque_r usada.");
          }
          Eliminar.dismnuirRecompensas("recompensas/tanque_r.xml");
          if (Eliminar.obtenerDatos("recompensas/tanque_r.xml") < 1) {
            Eliminar.borrarXML("recompensas/tanque_r.xml");
            logPisc.escribirEnArchivoErrores("Recompensa tanque_r usada.");
            transPisc.escribirEnArchivo("Recompensa tanque_r usada.");
          }
          control = false;
          break;
        default:
          System.out.println("Selecciona una opción válida :(");
      }
    } while(control);
  }

  /**
   * Guarda el estado actual una partida en un archivo JSON.
   * Los datos guardados incluyen la información de la empresa, día, monedas, estadísticas y detalles de las piscifactorías,
   * tanques y peces en el sistema.
   */
  public void guardar() {
    JsonObject estructuraJson = new JsonObject();
    JsonArray pecesImplementados = new JsonArray();
    pecesImplementados.add(AlmacenPropiedades.TILAPIA_NILO.getNombre());
    pecesImplementados.add(AlmacenPropiedades.LUCIO_NORTE.getNombre());
    pecesImplementados.add(AlmacenPropiedades.CORVINA.getNombre());
    pecesImplementados.add(AlmacenPropiedades.SALMON_CHINOOK.getNombre());
    pecesImplementados.add(AlmacenPropiedades.PEJERREY.getNombre());

    pecesImplementados.add(AlmacenPropiedades.LENGUADO_EUROPEO.getNombre());
    pecesImplementados.add(AlmacenPropiedades.CABALLA.getNombre());
    pecesImplementados.add(AlmacenPropiedades.ROBALO.getNombre());
    pecesImplementados.add(AlmacenPropiedades.DORADA.getNombre());
    pecesImplementados.add(AlmacenPropiedades.SARGO.getNombre());

    pecesImplementados.add(AlmacenPropiedades.ARENQUE_ATLANTICO.getNombre());
    pecesImplementados.add(AlmacenPropiedades.SALMON_ATLANTICO.getNombre());

    estructuraJson.add("implementados", pecesImplementados);
    // Añadir campos al objeto JSON
    estructuraJson.addProperty("empresa", nombreEmpresa);
    estructuraJson.addProperty("dia", dias);
    estructuraJson.addProperty("monedas", Monedero.getInstance().getMonedas());
    estructuraJson.addProperty("orca", Stats.getStats().exportarDatos(Stats.getPecesImplementados()));

    // Añadir el objeto "edificios"
    JsonObject edificiosObjeto = new JsonObject();
    JsonObject almacenObjeto = new JsonObject();
    JsonObject comidaObjeto = new JsonObject();
    if (AlmacenCentral.getInstance() != null) {
      almacenObjeto.addProperty("disponible", true);
      almacenObjeto.addProperty("capacidad", AlmacenCentral.getInstance().getComidaMax());
      comidaObjeto.addProperty("general", AlmacenCentral.getInstance().getComida());;
    } else {
      almacenObjeto.addProperty("disponible", false);
      almacenObjeto.addProperty("capacidad", 200);
      comidaObjeto.addProperty("general", 0);
    }
    almacenObjeto.add("comida", comidaObjeto);
    edificiosObjeto.add("almacen", almacenObjeto);
    estructuraJson.add("edificios", edificiosObjeto);

    // Añadir el array "piscifactorias"
    JsonArray piscifactoriasArray = new JsonArray();
    for (Piscifactoria pisc : piscifactorias) {
      JsonObject piscifactoriaObjeto = new JsonObject();
      piscifactoriaObjeto.addProperty("nombre", pisc.getNombre());
      if (pisc instanceof IRio) {
        piscifactoriaObjeto.addProperty("tipo", 0);
      } else {
        piscifactoriaObjeto.addProperty("tipo", 1);
      }
      piscifactoriaObjeto.addProperty("capacidad", pisc.getComidaMaxima());
      JsonObject comidaPiscifactoriaObjeto = new JsonObject();
      comidaPiscifactoriaObjeto.addProperty("general", pisc.getComidaActual());
      piscifactoriaObjeto.add("comida", comidaPiscifactoriaObjeto);

      // Añadir el array "tanques" dentro de "piscifactorias"
      JsonArray tanquesArray = new JsonArray();
      for (Tanque<? extends Pez> tanque: pisc.getTanques()) {
        JsonObject tanqueObjeto = new JsonObject();
        if (!tanque.getPeces().isEmpty()) {
          tanqueObjeto.addProperty("pez", tanque.getPeces().get(0).getDatos().getNombre());
          tanqueObjeto.addProperty("num", tanque.getPeces().size());
          JsonObject datosObjeto = new JsonObject();
          datosObjeto.addProperty("vivos", tanque.getPecesVivos());
          datosObjeto.addProperty("maduros", tanque.getPecesMaduros());
          datosObjeto.addProperty("fertiles", tanque.getPecesFertiles());
          tanqueObjeto.add("datos", datosObjeto);

          // Añadir el array "peces" dentro de "tanques"
          JsonArray pecesArray = new JsonArray();
          for (Pez pez : tanque.getPeces()) {
            JsonObject pezObjeto = new JsonObject();
            pezObjeto.addProperty("edad", pez.getEdad());
            if (pez.isSexo()) {
              pezObjeto.addProperty("sexo", true);
            } else {
              pezObjeto.addProperty("sexo", false);
            }
            if (pez.isVida()) {
              pezObjeto.addProperty("vivo", true);
            } else {
              pezObjeto.addProperty("vivo", false);
            }
            if (pez.verificarMadurez()) {
              pezObjeto.addProperty("maduro", true);
            } else {
              pezObjeto.addProperty("maduro", false);
            }
            if (pez.isFertilidad()) {
              pezObjeto.addProperty("fertil", true);
            } else {
              pezObjeto.addProperty("fertil", false);
            }
            pezObjeto.addProperty("ciclo", pez.getCiclo());
            if (pez.isAlimentado()) {
              pezObjeto.addProperty("alimentado", true);
            } else {
              pezObjeto.addProperty("alimentado", false);
            }
            pecesArray.add(pezObjeto);
          }
          tanqueObjeto.add("peces", pecesArray);
        } else {
          tanqueObjeto.addProperty("pez", "");
          tanqueObjeto.addProperty("num", 0);
          JsonObject datosObjeto = new JsonObject();
          datosObjeto.addProperty("vivos", 0);
          datosObjeto.addProperty("maduros", 0);
          datosObjeto.addProperty("fertiles", 0);
          tanqueObjeto.add("datos", datosObjeto);

        }
        tanquesArray.add(tanqueObjeto);
      }
      piscifactoriaObjeto.add("tanques", tanquesArray);
      piscifactoriasArray.add(piscifactoriaObjeto);
    }

    estructuraJson.add("piscifactorias", piscifactoriasArray);
    Gson gson = new GsonBuilder().setPrettyPrinting().create();
    String json = gson.toJson(estructuraJson);
    String nombreArchivo = "saves" + File.separator + this.nombreEmpresa + ".save";

// Crear un objeto File con la ruta del archivo
    File archivo = new File(nombreArchivo);

    try (FileWriter writer = new FileWriter(archivo)) {
      // Escribir el JSON en el archivo
      writer.write(json);

      // Log para indicar que el sistema ha sido guardado
      logPisc.escribirEnArchivo("Sistema guardado en: " + nombreArchivo);
    } catch (IOException e) {
    logPisc.escribirEnArchivoErrores("Error al guardar la partida");
    }    logPisc.escribirEnArchivo("Sistema guardado.");
  }
  public void borrarPedidos() {
      DAOPedidos.borrarTodosLosPedidos();
      transPisc.escribirEnArchivo("Los pedidos han sido borrados");
      logPisc.escribirEnArchivo("Los pedidos han sido borrados");
      
   
  }
  public void listarPedidos() {
    List<Pedido> pedidos = new ArrayList<>();

    try (ResultSet resultSet = DAOPedidos.obtenerPedidos()) {
        while (resultSet.next()) {
            int numeroReferencia = resultSet.getInt("numero_referencia");
            int idCliente = resultSet.getInt("id_cliente");
            int idPez = resultSet.getInt("id_pez");
            int cantidadSolicitada = resultSet.getInt("cantidad_solicitada");
            int cantidadEnviada = resultSet.getInt("cantidad_enviada");

            Pedido pedido = new Pedido(numeroReferencia, idCliente, idPez, cantidadSolicitada, cantidadEnviada);
            pedidos.add(pedido);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    for (Pedido pedido : pedidos) {
        ResultSet resultSetCliente = DAOPedidos.obtenerNombreCliente(pedido.getIdCliente());
        ResultSet resultSetPez = DAOPedidos.obtenerNombrePez(pedido.getIdPez());

        try {
            String nombreCliente = resultSetCliente.next() ? resultSetCliente.getString("nombre") : "Cliente no encontrado";
            String nombrePez = resultSetPez.next() ? resultSetPez.getString("nombre") : "Pez no encontrado";

            double porcentaje = ((double) pedido.getCantidadEnviada() / pedido.getCantidadSolicitada()) * 100;
            System.out.println("[" + pedido.getNumeroReferencia() + "]" + nombreCliente + ":" + nombrePez + " "
                    + pedido.getCantidadSolicitada() + "/" + pedido.getCantidadEnviada() + "(" + porcentaje + "%)");
        } catch (SQLException e) {
          logPisc.escribirEnArchivoErrores("Error, al listar los pedidos");
          e.printStackTrace();
        }
    }
}

public void enviarPedido() {
  try {
      int seleccion = -1;
      ArrayList<Tanque<? extends Pez>> tanquesfilt = new ArrayList<>();
      int numRef = 0; // Declarar numRef fuera del bloque if
      String nombreCliente = ""; 

      listarPedidos();
      System.out.println("Selecciona un Pedido (0 para salir): ");
      seleccion = InputHelper.inputIntOption();
      if (seleccion == 0) {
          System.out.println("Saliendo...");
          return;
      }
      
      ResultSet resultSetPedido = DAOPedidos.obtenerPedidoPorReferencia(seleccion);
      if (resultSetPedido.next()) {
        numRef = resultSetPedido.getInt("numero_referencia");
        int idCliente = resultSetPedido.getInt("id_cliente");
        ResultSet resultSetCliente = DAOPedidos.obtenerNombreCliente(idCliente);
        if (resultSetCliente.next()) { 
            nombreCliente = resultSetCliente.getString("nombre"); 
        }
    }

      Pedido pedido = new Pedido(resultSetPedido.getInt("numero_referencia"), resultSetPedido.getInt("id_cliente"),
              resultSetPedido.getInt("id_pez"), resultSetPedido.getInt("cantidad_solicitada"),
              resultSetPedido.getInt("cantidad_enviada"));

      int cantNece = DAOPedidos.calcularCantidadPeces(pedido);

      ResultSet resultSetPez = DAOPedidos.obtenerNombrePez(pedido.getIdPez());
      if (!resultSetPez.next()) {
          System.out.println("Pez no encontrado.");
          return;
      }

      String nombrePez = resultSetPez.getString("nombre");

      // Mostrar lista de tanques disponibles con índice comenzando en 1
      System.out.println("Tanques disponibles:");
      int indiceTanque = 1;
      for (Piscifactoria pisc : piscifactorias) {
          for (Tanque<? extends Pez> tanque : pisc.getTanques()) {
              if (tanque.getTipoPezTank().equals(nombrePez)) {
                  tanquesfilt.add(tanque);
                  System.out.println(indiceTanque);
                  tanque.showStatus();
                  indiceTanque++;
              }
          }
      }

      if (tanquesfilt.isEmpty()) {
          System.out.println("No hay tanques disponibles para este tipo de pez.");
          return;
      }

      System.out.print("De qué tanque quieres restar peces: ");
      int tanqueARestar = InputHelper.inputIntOption();
      System.out.println(tanqueARestar);
      Tanque<? extends Pez> seleccionado = tanquesfilt.get(tanqueARestar - 1);

      // Obtener posiciones de los peces maduros
      ArrayList<Integer> posicionesMaduros = posicionesPecesMaduros(seleccionado);
      ArrayList<Pez> pecesMaduros = new ArrayList<>();

      // Agregar los peces maduros a la lista y eliminarlos del tanque
      for (int i = posicionesMaduros.size() - 1; i >= 0 && pecesMaduros.size() < cantNece; i--) {
          int posicion = posicionesMaduros.get(i);
          Pez pez = seleccionado.peces.remove(posicion);
          pecesMaduros.add(pez);
      }
      // Actualizar la cantidad enviada en la base de datos con el tamaño de la lista de peces maduros
      DAOPedidos.actualizarCantidadEnviada(pedido.getNumeroReferencia(), pecesMaduros.size());
      
      transPisc.escribirEnArchivo("Pedido de"+ nombreCliente+ "con referencia de "+numRef+" Enviado");
      logPisc.escribirEnArchivo("Pedido de"+ nombreCliente+ "con referencia de "+numRef+" Enviado");
      transPisc.escribirEnArchivo("Enviados"+  pecesMaduros.size() + " peces"+ nombrePez +" al pedido de"+nombreCliente +" con referencia "+ numRef);
      logPisc.escribirEnArchivo("Enviados"+  pecesMaduros.size() + " peces"+ nombrePez +" al pedido de"+nombreCliente +" con referencia "+ numRef);

      System.out.println("Peces maduros enviados y actualización de cantidad realizada correctamente.");
      
      ResultSet rsPedidoFinal = DAOPedidos.obtenerPedidoPorReferencia(seleccion);

      if (rsPedidoFinal.next()) {
          int cantidadSolicitadaFinal = rsPedidoFinal.getInt("cantidad_solicitada");
          int cantidadEnviadaFinal = rsPedidoFinal.getInt("cantidad_enviada");

          if (cantidadEnviadaFinal == cantidadSolicitadaFinal) {
              generarRecompensa();
          }
      } else {
          System.out.println("No se encontró el pedido final.");
      }
      

  } catch (SQLException e) {
      logPisc.escribirEnArchivoErrores("Error, no se han podido enviar el pedido");
      throw new RuntimeException(e);
  }
}

  // Método para generar recompensa
  private void generarRecompensa() {
    // Calculando probabilidades
    double probabilidadRecompensaComida = 0.5;
    double probabilidadRecompensaDinero = 0.4;
    double probabilidadRecompensaTanque = 0.1;

    double probabilidadTipoTanqueRio = 0.6;
    double probabilidadTipoTanqueMar = 0.5;

    double probabilidadNivel1 = 0.6;
    double probabilidadNivel2 = 0.3;
    double probabilidadNivel3 = 0.1;

    // Generando tipo de recompensa
    double randomRecompensa = Math.random();
    if (randomRecompensa < probabilidadRecompensaComida) {
      // Agregar recompensa de comida
      agregarRecompensaComida();
    } else if (randomRecompensa < probabilidadRecompensaComida + probabilidadRecompensaDinero) {
      // Agregar recompensa de dinero
      agregarRecompensaDinero();
    } else {
      // Agregar recompensa de tanque
      agregarRecompensaTanque();
    }
  }

  // Método para agregar recompensa de comida
  private void agregarRecompensaComida() {
    // Calculando probabilidades de nivel
    double probabilidadNivel1 = 0.6;
    double probabilidadNivel2 = 0.3;
    double probabilidadNivel3 = 0.1;

    // Generando nivel de recompensa de comida
    double randomNivel = Math.random();
    if (randomNivel < probabilidadNivel1) {
      Crear.darComida(1);
      // Agregar recompensa de comida de nivel 1
      System.out.println("Se ha agregado una recompensa de comida de nivel 1.");
    } else if (randomNivel < probabilidadNivel1 + probabilidadNivel2) {
      Crear.darComida(2);

      // Agregar recompensa de comida de nivel 2
      System.out.println("Se ha agregado una recompensa de comida de nivel 2.");
    } else {
      Crear.darComida(3);
      // Agregar recompensa de comida de nivel 3
      System.out.println("Se ha agregado una recompensa de comida de nivel 3.");
    }
  }

  // Método para agregar recompensa de dinero
  private void agregarRecompensaDinero() {
    // Calculando probabilidades de nivel
    double probabilidadNivel1 = 0.6;
    double probabilidadNivel2 = 0.3;
    double probabilidadNivel3 = 0.1;

    // Generando nivel de recompensa de dinero
    double randomNivel = Math.random();
    if (randomNivel < probabilidadNivel1) {
      Crear.darMonedas(1);
      // Agregar recompensa de dinero de nivel 1
      System.out.println("Se ha agregado una recompensa de dinero de nivel 1.");
    } else if (randomNivel < probabilidadNivel1 + probabilidadNivel2) {
      Crear.darMonedas(2);
      // Agregar recompensa de dinero de nivel 2
      System.out.println("Se ha agregado una recompensa de dinero de nivel 2.");
    } else {
      Crear.darMonedas(3);
      // Agregar recompensa de dinero de nivel 3
      System.out.println("Se ha agregado una recompensa de dinero de nivel 3.");
    }
  }

  // Método para agregar recompensa de tanque
  private void agregarRecompensaTanque() {
    // Calculando probabilidades de tipo de tanque
    double probabilidadTipoTanqueRio = 0.6;
    double probabilidadTipoTanqueMar = 0.5;

    // Generando tipo de tanque de recompensa
    double randomTipo = Math.random();
    if (randomTipo < probabilidadTipoTanqueRio) {
      Crear.addPisci("A", "r");
      // Agregar recompensa de tanque de tipo río
      System.out.println("Se ha agregado una recompensa de tanque de tipo río.");
    } else {
      Crear.addPisci("A", "m");

      // Agregar recompensa de tanque de tipo mar
      System.out.println("Se ha agregado una recompensa de tanque de tipo mar.");
    }
  }
  public static ArrayList<Integer> posicionesPecesMaduros(Tanque<? extends Pez> tanque) {
    ArrayList<Integer> posicionesMaduros = new ArrayList<>();
    for (int i = 0; i < tanque.getPeces().size(); i++) {
      Pez pez = tanque.peces.get(i);
      if (pez.isMaduro()) {
        posicionesMaduros.add(i);
      }
    }
    return posicionesMaduros;
  }
  /**
   * Carga una partida previamente guardada desde un archivo JSON.
   * @param partida Nombre del archivo de guardado.
   */
  public void load(String partida) {
    JsonReader reader = null;
    JsonObject jsonObject = null;
    File file = new File("saves/" + partida);
    try {
      reader = new JsonReader(new BufferedReader(new FileReader(file)));
      jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
      String empresa = jsonObject.getAsJsonPrimitive("empresa").getAsString();
      transPisc = TransPisc.getInstance(empresa);
      logPisc = LogPisc.getInstance(empresa);
      int dia = jsonObject.getAsJsonPrimitive("dia").getAsInt();
      int monedas = jsonObject.getAsJsonPrimitive("monedas").getAsInt();
      String orca = jsonObject.getAsJsonPrimitive("orca").getAsString();
      this.nombreEmpresa = empresa;
      this.dias = dia;
      Monedero.getInstance().setMonedas(monedas);
      Estadisticas stats = new Estadisticas(Stats.getPecesImplementados(), orca);
      // Extraer datos del objeto "edificios"
      JsonObject edificiosObjeto = jsonObject.getAsJsonObject("edificios");
      JsonObject almacenObjeto = edificiosObjeto.getAsJsonObject("almacen");
      boolean almacenDisponible = almacenObjeto.getAsJsonPrimitive("disponible").getAsBoolean();
      int almacenCapacidad = almacenObjeto.getAsJsonPrimitive("capacidad").getAsInt();
      int almacenComidaGeneral = almacenObjeto.getAsJsonObject("comida").getAsJsonPrimitive("general")
              .getAsInt();
      if (almacenDisponible) {
        AlmacenCentral.getInstance().setComidaMax(almacenCapacidad);
        AlmacenCentral.getInstance().setComida(almacenComidaGeneral);
      }
      // Extraer datos del array "piscifactorias"
      JsonArray piscifactoriasArray = jsonObject.getAsJsonArray("piscifactorias");

      for (int i = 0; i < piscifactoriasArray.size(); i++) {
        JsonObject piscifactoriaObjeto = piscifactoriasArray.get(i).getAsJsonObject();
        String nombrePiscifactoria = piscifactoriaObjeto.getAsJsonPrimitive("nombre").getAsString();
        int tipoPiscifactoria = piscifactoriaObjeto.getAsJsonPrimitive("tipo").getAsInt();
        int capacidadPiscifactoria = piscifactoriaObjeto.getAsJsonPrimitive("capacidad").getAsInt();
        int comidaGeneralPiscifactoria = piscifactoriaObjeto.getAsJsonObject("comida")
                .getAsJsonPrimitive("general").getAsInt();
        Piscifactoria piscAux;
        if (tipoPiscifactoria == 0) {
          piscAux = new PiscRio(nombrePiscifactoria, comidaGeneralPiscifactoria, capacidadPiscifactoria);
        } else {
          piscAux = new PiscMar(nombrePiscifactoria, comidaGeneralPiscifactoria, capacidadPiscifactoria);
        }
        // Extraer datos del array "tanques"
        JsonArray tanquesArray = piscifactoriaObjeto.getAsJsonArray("tanques");
        ArrayList<Tanque<? extends Pez>> tanquesAux = new ArrayList<>();
        for (int idx = 0; idx < tanquesArray.size(); idx++) {
          JsonObject tanqueObjeto = tanquesArray.get(idx).getAsJsonObject();
          int numTanque = tanqueObjeto.getAsJsonPrimitive("num").getAsInt();
          String nombrePez = tanqueObjeto.getAsJsonPrimitive("pez").getAsString();
          Tanque tanqueAux;
          if (tipoPiscifactoria == 0) {
            tanqueAux = new Tanque("Tanque" + idx, 25);
          } else {
            tanqueAux = new Tanque("Tanque" + idx, 100);
          }
          // Extraer datos del array "peces"
          JsonArray peces = tanqueObjeto.getAsJsonArray("peces");
          if (peces != null) {
            for (int k = 0; k < peces.size(); k++) {
              JsonObject pezObjeto = peces.get(k).getAsJsonObject();
              int edadPez = pezObjeto.getAsJsonPrimitive("edad").getAsInt();
              boolean sexo = pezObjeto.getAsJsonPrimitive("sexo").getAsBoolean();
              boolean vivo = pezObjeto.getAsJsonPrimitive("vivo").getAsBoolean();
              boolean maduro = pezObjeto.getAsJsonPrimitive("maduro").getAsBoolean();
              boolean fertil = pezObjeto.getAsJsonPrimitive("fertil").getAsBoolean();
              int ciclo = pezObjeto.getAsJsonPrimitive("ciclo").getAsInt();
              boolean alimentado = pezObjeto.getAsJsonPrimitive("alimentado").getAsBoolean();
              Pez pez = null;
              switch (nombrePez) {
                case "Salmón atlántico":
                  pez = new SalmonAt();
                  break;
                case "Corvina":
                  pez = new Corvina();
                  break;
                case "Sargo":
                  pez = new Sargo();
                  break;
                case "Caballa":
                  pez = new Caballa();
                  break;
                case "Lenguado europeo":
                  pez = new LenguadoEu();
                  ;
                  break;
                case "Arenque del Atlantico":
                  pez = new Arenque();
                  break;
                case "Róbalo":
                  pez = new Robalo();
                  break;
                case "Dorada":
                  pez = new Dorada();
                  break;
                case "Lucio del norte":
                  pez = new LucioNor();
                  break;
                case "Pejerrey ":
                  pez = new Pejerrey();
                  break;
                case "Salmón chinook":
                  pez = new SalmonCh();
                  break;
                case "Tilapia del Nilo":
                  pez = new TilapiaNi();
                  break;
              }
              if (pez != null) {
                pez.setMaduro(maduro);
                pez.setEdad(edadPez);
                pez.setVida(vivo);
                pez.setFertilidad(fertil);
                pez.setCiclo(ciclo);
                pez.setAlimentado(alimentado);
                tanqueAux.getPeces().add(pez);
              }

            }
          }
          tanquesAux.add(tanqueAux);
        }
        piscAux.setTanques(tanquesAux);
        piscifactorias.add(piscAux);
      }
      logPisc.escribirEnArchivo("Sistema guardado.");
    } catch (FileNotFoundException ex) {
      logPisc.escribirEnArchivoErrores("Error al leer el JSON de guardado\n");

    } finally {
      try {
        reader.close();
      } catch (IOException e) {
        logPisc.escribirEnArchivoErrores("Error al cerrar el reader de JSON\n");
      }
    }
  }
}