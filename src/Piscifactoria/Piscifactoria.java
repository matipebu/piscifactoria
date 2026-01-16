package Piscifactoria;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Monedero.Monedero;
import Peces.*;
import Simulador.Simulador;
import Stats.Stats;
import Tanque.Tanque;
import estadisticas.Estadisticas;
import propiedades.AlmacenPropiedades;
import propiedades.PecesDatos;

/**
 * La clase piscifactoría representa el lugar en el que se crían y cuidan los peces. Hay de dos tipos,
 * de río y de mar, las cuales solo pueden albergar especies de dichos lugares.
 */
public class Piscifactoria {
    /**
     * Cantidad actual de comida en la piscifactoria.
     */
    protected int comidaActual;


    /**
     * Escáner utilizado para la entrada de datos.
     */
    public Scanner newScan = new Scanner(System.in);

    /**
     * Cantidad máxima de comida que puede almacenar la piscifactoria.
     */
    protected int comidaMaxima;
    /**
     * Capacidad máxima total de tanques en la piscifactoria.
     */
    protected int capacidadMaxima;
    /**
     * Nombre de la piscifactoria.
     */
    protected String nombre;

    /**
     * Tipo de la piscifactoria ("rio" o "mar").
     */
    protected String tipo;

    /**
     * Lista de tanques en la piscifactoria.
     */
    public ArrayList<Tanque<? extends Pez>> tanques;
    
     /**
     * Constructor de la clase Piscifactoria.
     * @param nombre El nombre de la piscifactoria.
     */
    public Piscifactoria(String nombre) {
        this.nombre = nombre;
        this.tanques = new ArrayList<Tanque<? extends Pez>>() ;
        this.comidaMaxima = obtenerComidaMaximaTanq();
        this.capacidadMaxima = obtenerCapacidadMaximaTanq();

    }

    /**
     * Calcula el porcentaje dado dos números.
     * @param numero1 Numerador.
     * @param numero2 Denominador.
     * @return Porcentaje calculado.
     */
    public double porcentaje(int numero1, int numero2){
        if (numero2 == 0) {
            return 0.0;
        }
        double porcentaje = (double) numero1 / numero2 * 100;
        porcentaje = Math.round(porcentaje * 10) / 10.0;
        return porcentaje;
    }


     /**
     * Muestra todos los datos del pez.
     */
    public void showStatus() {
        System.out.println("===============" + this.nombre + "===============");
        System.out.println("Tanques: " + getCantTanques());
        System.out.println("Ocupación: " + this.getPecesTotales() +"/"+this.getEspacioTotal()+ " (" +porcentaje(this.getPecesTotales(),this.getEspacioTotal()) + "%)");
        System.out.println("Peces vivos: " + this.getVivosTotales()+"/"+getPecesTotales() + " (" + porcentaje(this.getVivosTotales(),getPecesTotales()) +"%)");
        System.out.println("Peces alimentados:" + this.getPecesAlimentadossTotales()+"/"+this.getVivosTotales() + " (" + porcentaje(this.getPecesAlimentadossTotales(),this.getVivosTotales())+"%)");
        System.out.println("Hembras / Machos: " );
        System.out.println("Fértiles: fértiles / vivos");
        System.out.println("Almacén de comida: " + this.getComidaActual()+ "/" + this.getComidaMaxima());
    }

    /**
     * Muestra un menú de la información de cada tanque.
     */
    public void showTankStatus() {
        int indice =1;
        for ( Tanque<? extends Pez> tnq: tanques) {
            System.out.println(indice);
            tnq.showStatus();
            System.out.println("Tipo: " + tnq.getTipoPezTank());
            indice++;
        }

    }

    /**
     * Añade un nuevo tanque a la piscifactoria.
     *
     * @param tipo Tipo de tanque a agregar.
     */
    public void addTank(int tipo){
        System.out.print("Dime Nombre del tanque");
        String nom = newScan.nextLine();
        Tanque tanque = new Tanque<Pez>(nom, tipo);
        this.tanques.add(tanque);
        if (tipo==25){
            Monedero.getInstance().comprar(150);
        }else{
            Monedero.getInstance().comprar(600);
        }
    }
    /**
     * Muestra los peces de un determindo tanque.
     * @param indice El índice del tanque que se desea mostrar.
     */
    public void showFishStatus(int indice) {
        int contador =0;
        for ( Tanque<? extends Pez> tnq: tanques) {
            if (indice == contador){
                 tnq.showFishStatus();
            }
            contador++;
        }
    }

    /**
     * Muestra el estado del depósito de comida en la piscifactoria.
     */
    public void showFood(){
        System.out.println("Deposito de comida de la piscifactoria"+ this.nombre+ "al" + (comidaActual/comidaMaxima)*100 + "% de capacidad" + comidaActual +"/"+ comidaMaxima);     
    }

    /**
     * Muestra la ocupación de un tanque
     */
    public void showCapacity(){
        for (Tanque tanque : tanques){
            tanque.showCapacity(this.nombre);
        }
    }

    public void repro(Tanque<? extends Pez> tanque, Estadisticas stats){
        if(this instanceof IRio){
            reproRio(tanque, stats);
        }else {
            reproMar(tanque, stats);
        }
    }

    private void reproMar(Tanque<? extends Pez> tanque, Estadisticas stats) {
        ArrayList<? extends Pez> peces = tanque.getPeces();
        ArrayList<Pez> pecesNacidos = new ArrayList<>();
        if (!tanque.completo()) {
            for (Pez pez : peces) {
                boolean sexo;
                if (tanque.getSiguienteSexo()) {
                    sexo = true;
                } else {
                    sexo = false;
                }
                if (pez.isVida() && pez.isFertilidad() && !pez.isReproducido()) {
                    for (Pez pez2 : peces) {
                        if (!pez.equals(pez2)) {
                            if (pez2.isFertilidad() && !pez.isSexo()==pez2.isSexo()
                                    && !pez2.isReproducido()) {
                                String nombre = pez.getDatos().getNombre();
                                switch (nombre) {
                                    case "Lenguado europeo":
                                        for (int i = 0; i < AlmacenPropiedades.LENGUADO_EUROPEO.getHuevos(); i++) {
                                            pecesNacidos.add(new TilapiaNi(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Lenguado europeo");
                                        break;
                                    case "Caballa":
                                        for (int i = 0; i < AlmacenPropiedades.CABALLA.getHuevos(); i++) {
                                            pecesNacidos.add(new LucioNor(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Caballa");
                                        break;
                                    case "Sargo":
                                        for (int i = 0; i < AlmacenPropiedades.SARGO.getHuevos(); i++) {
                                            pecesNacidos.add(new Sargo(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Sargo");
                                        break;
                                    case "Robalo":
                                        for (int i = 0; i < AlmacenPropiedades.ROBALO.getHuevos(); i++) {
                                            pecesNacidos.add(new SalmonCh(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Robalo");
                                        break;
                                    case "Arenque del atlantico ":
                                        for (int i = 0; i < AlmacenPropiedades.ARENQUE_ATLANTICO.getHuevos(); i++) {
                                            pecesNacidos.add(new Pejerrey(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Arenque del atlantico");
                                        break;

                                    case "Dorada":
                                        for (int i = 0; i < AlmacenPropiedades.DORADA.getHuevos(); i++) {
                                            pecesNacidos.add(new Dorada(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Dorada");
                                        break;
                                    case "Salmon atlantico":
                                        for (int i = 0; i < AlmacenPropiedades.SALMON_ATLANTICO.getHuevos(); i++) {
                                            pecesNacidos.add(new SalmonAt(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Salmon atlantico");
                                        break;
                                    default:
                                        break;
                                }
                                if(!pez.isSexo()&& pez.getCiclo()<=0){
                                    pez.setCiclo(pez.getDatos().getCiclo());
                                    pez.setReproducido(false);
                                }
                                 if(!pez2.isSexo()&& pez2.getCiclo()<=0){
                                     pez2.setCiclo(pez2.getDatos().getCiclo());
                                     pez.setReproducido(false);
                                 }
                            }
                        }
                    }
                }
            }
            for (Pez pez3 : pecesNacidos) {
                tanque.addFish(pez3);
            }
            if (pecesNacidos.size() != 0) {
                System.out.println("Han nacido " + pecesNacidos.size() + " pez/peces.");
            }

        } else {
            System.out.println("No pueden nacer más peces porque el tanque esta lleno.");

        }
    }

    private void reproRio(Tanque<? extends Pez> tanque, Estadisticas stats) {
        ArrayList<? extends Pez> peces = tanque.getPeces();
        ArrayList<Pez> pecesNacidos = new ArrayList<>();
        if (!tanque.completo()) {
            for (Pez pez : peces) {
                boolean sexo;
                if (tanque.getSiguienteSexo()) {
                    sexo = true;
                } else {
                    sexo = false;
                }
                if (pez.isVida() && pez.isFertilidad() && !pez.isReproducido()) {
                    for (Pez pez2 : peces) {
                        if (!pez.equals(pez2)) {
                            if (pez2.isFertilidad() && !pez.isSexo()==pez2.isSexo()
                                    && !pez2.isReproducido()) {
                                String nombre = pez.getDatos().getNombre();
                                switch (nombre) {
                                    case "Tilapia del nilo":
                                        for (int i = 0; i < AlmacenPropiedades.TILAPIA_NILO.getHuevos(); i++) {
                                            pecesNacidos.add(new TilapiaNi(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Tilapia del nilo");
                                        break;
                                    case "Lucio del norte":
                                        for (int i = 0; i < AlmacenPropiedades.LUCIO_NORTE.getHuevos(); i++) {
                                            pecesNacidos.add(new LucioNor(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Lucio del norte");
                                        break;
                                    case "Corvina":
                                        for (int i = 0; i < AlmacenPropiedades.CORVINA.getHuevos(); i++) {
                                            pecesNacidos.add(new Corvina(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Corvina");
                                        break;
                                    case "Salmon chinook":
                                        for (int i = 0; i < AlmacenPropiedades.SALMON_CHINOOK.getHuevos(); i++) {
                                            pecesNacidos.add(new SalmonCh(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Salmon chinook");
                                        break;
                                    case "Pejerrey ":
                                        for (int i = 0; i < AlmacenPropiedades.PEJERREY.getHuevos(); i++) {
                                            pecesNacidos.add(new Pejerrey(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Pejerrey");
                                        break;

                                    case "Dorada":
                                        for (int i = 0; i < AlmacenPropiedades.DORADA.getHuevos(); i++) {
                                            pecesNacidos.add(new Dorada(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Dorada");
                                        break;
                                    case "Salmon atlantico":
                                        for (int i = 0; i < AlmacenPropiedades.SALMON_ATLANTICO.getHuevos(); i++) {
                                            pecesNacidos.add(new SalmonAt(0, sexo, true));
                                        }
                                        pez.setReproducido(true);
                                        pez2.setReproducido(true);
                                        stats.registrarNacimiento("Salmon atlantico");
                                        break;
                                    default:
                                        break;
                                }
                               if(!pez.isSexo()&& pez.getCiclo()<=0){
                                   pez.setCiclo(pez.getDatos().getCiclo());
                                   pez.setReproducido(false);
                               }
                                if(!pez2.isSexo()&& pez2.getCiclo()<=0){
                                    pez2.setCiclo(pez2.getDatos().getCiclo());
                                    pez.setReproducido(false);
                                }
                            }
                        }

                    }
                }
            }
            for (Pez pez3 : pecesNacidos) {
                tanque.addFish(pez3);
            }
            if (pecesNacidos.size() != 0) {
                System.out.println("Han nacido " + pecesNacidos.size() + " pez/peces.");
            }

        } else {
            System.out.println("No pueden nacer más peces porque el tanque esta lleno.");

        }

    }

    /**
     * Simula el avance de un día en la piscifactoria, actualizando el estado de los tanques.
     */
    public void nextDay() {
        for (Tanque<? extends Pez> tanque : tanques) {
            
            tanque.nextDay(tanque, this);
            repro(tanque, Simulador.stats);
            
        }

    }

    /**
     * Vende peces que son adultos y fértiles, obteniendo monedas y actualizando el monedero.
     */
    public void sellFish() {
        int totalmon = 0;
        int totalpez = 0;

        for (Tanque<? extends Pez> tanque : tanques) {
            for (Pez pez : tanque.getPeces()) {
                if (pez.isVida()) {
                    PecesDatos datos = pez.getDatos();
                    double precioDecimal = datos.getMonedas() / 2.0; // Convertir a double para obtener resultado decimal
                    int precio = (int) Math.floor(precioDecimal); // Redondear hacia abajo
                    totalmon += precio;
                    Monedero.getInstance().vender(precio);
                    totalpez++;
                    System.out.println(Monedero.getInstance().getMonedas());
                    Stats.getStats().registrarVenta(pez.getDatos().getNombre(), pez.getDatos().getMonedas());
                    Simulador.transPisc.escribirEnArchivo("Vendidos " + totalpez + " peces de la piscifactoría"+ this.nombre +"de forma manual.");
                    Simulador.logPisc.escribirEnArchivo("Vendidos " + totalpez + " peces de la piscifactoría "+ this.nombre + "de forma manual.");
                }
            }
            tanque.limpiarPeces();
        }
    }
     /**
     * Realiza una mejora en la cantidad de comida disponible en la piscifactoria.
     *
     */
    public void upgradeFood() {
        Monedero monedas = Monedero.getInstance();
        int cantAument = 0;
       if (this instanceof IRio) {
            if(!(this.comidaMaxima==250)){
                if(monedas.getMonedas()>=100){
                    if (!(100>Monedero.getInstance().getMonedas())){
                        Monedero.getInstance().comprar(100);
                    }
                    setComidaMaxima(25+this.comidaMaxima);
                    cantAument = 25;
                    System.out.println("Almacen de la comida de la piscifactoria "+ this.nombre + " mejorado. Su cacidad en " + cantAument + " hasta un total de " + this.capacidadMaxima); 
                } else{
                    Simulador.logPisc.escribirEnArchivoErrores("Dinero Insuficiente");
                }
            }
        } else {
            if(!(this.comidaMaxima==1000)){
                if(monedas.getMonedas()>=200){
                    monedas.comprar(200);                    
                    setComidaMaxima(100+this.comidaMaxima);
                    cantAument = 100;
                    System.out.println("Almacen de la comida de la piscifactoria "+ this.nombre + " mejorado. Su cacidad en " + cantAument + " hasta un total de " + this.capacidadMaxima); 
                } else{
                    Simulador.logPisc.escribirEnArchivoErrores("Dinero Insuficiente");
                }
            }
        }

    }

    /**
     * Busca un tanque óptimo para añadir un pez.
     *
     * @param p Pez que se desea añadir.
     * @return Tanque óptimo.
     */
    public Tanque<? extends Pez> buscarTanq(Pez p) {
            ArrayList<Tanque<? extends Pez>> compatibles = new ArrayList<>();
            for (Tanque<? extends Pez> tanque : tanques) {
                if (tanque.compararTipo(p)) {
                    compatibles.add(tanque);
                }
            }
            return compatibles.get(0);
        }

    /**
     * Añade un pez a la piscifactoria, comprándolo y colocándolo en el tanque óptimo.
     *
     * @param pez Pez que se desea añadir.
     */
    public void anadirPez(Pez pez) {
        Tanque tanqueOptimo = buscarTanq(pez);
        boolean sexo= tanqueOptimo.contarSexo();
        pez.setSexo(sexo);

        if (tanqueOptimo == null) {
            System.out.println("No tienes un tanque disponible!");
            Simulador.logPisc.escribirEnArchivoErrores("No tienes un tanque disponible!");

            return;
        }
        int precio = pez.getDatos().getCoste();
        if(!(precio >Monedero.getInstance().getMonedas())){
            tanqueOptimo.addFish(pez);

            System.out.println("Se ha comprado: " + pez.getDatos().getNombre());
            Monedero.getInstance().comprar(precio);
            if (pez.isSexo()) {
                Simulador.transPisc.escribirEnArchivo(pez.getDatos().getNombre()+"(M) comprado. Añadido al tanque "+tanqueOptimo+" de la piscifactoría " + this.nombre);
                Simulador.logPisc.escribirEnArchivo(pez.getDatos().getNombre()+"(M) comprado. Añadido al tanque "+tanqueOptimo+" de la piscifactoría "+ this.nombre);
            } else{
                Simulador.transPisc.escribirEnArchivo(pez.getDatos().getNombre()+"(H) comprado. Añadido al tanque "+tanqueOptimo+" de la piscifactoría "+ this.nombre);
                Simulador.logPisc.escribirEnArchivo(pez.getDatos().getNombre()+"(H) comprado. Añadido al tanque "+tanqueOptimo+" de la piscifactoría "+ this.nombre);
            }


        }
    }
    public boolean checkSexoNextPez() {
        int votosMacho = 0;
        int votosHembra = 0;
        for (Tanque myTanque : tanques) {
            if (myTanque.checkSexoNextPez()) {
                votosMacho += 1;
            } else {
                votosHembra += 1;
            }
        }
        return votosMacho >= votosHembra;
    }
    /**
     * Añade un pez al tanque óptimo en la piscifactoria.
     *Es una de las opciones ocultas para meter un pez en la piscifactoria.
     *
     * @param pez Pez que se desea añadir.
     */
    public void anadirPez98(Pez pez) {
        Tanque tanqueOptimo = buscarTanq(pez);
        boolean sexo= tanqueOptimo.contarSexo();
        pez.setSexo(sexo);
        if (tanqueOptimo == null) {
            System.out.println("No tienes un tanque disponible!");
            return;
        }
        tanqueOptimo.addFish(pez);
        tanqueOptimo.addFish(pez);
        tanqueOptimo.addFish(pez);
        tanqueOptimo.addFish(pez);


        System.out.println("Se ha comprado: " + pez.getDatos().getNombre());
    }

     /**
     * Obtiene el nombre de la piscifactoria.
     * @return Nombre de la piscifactoria.
     */
    public String getNombre() {
        return nombre;
    }
    /**
     * Establece el nombre de la piscifactoria.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
     /**
     * Obtiene la cantidad máxima de comida de un tanque, dependiendo del tipo de piscifactoria.
     * @return La cantidad máxima comida de un tanque.
     */
    public int obtenerComidaMaximaTanq() {
        if (this instanceof IRio) {
            return 25;
        } else {
            return 100;
        }
    }

    /**
     * Obtiene la canpacidad máxima de comida de un tanque, dependiendo del tipo de piscifactoria.
     * @return La capacidad máxima comida de un tanque.
     */
    public int obtenerCapacidadMaximaTanq() {
        if (this instanceof IRio) {
            return 25;
        } else {
            return 100;
        }
    }

    /**
     * Establece la cantidad máxima de comida en la piscifactoria.
     * @param comidaMaxima La nueva cantidad máxima de comida en la piscifactoria.
     */
    public void setComidaMaxima(int comidaMaxima) {
        this.comidaMaxima = comidaMaxima;
    }

    /**
     * Obtiene la cantidad actual de comida en la piscifactoria.
     * @return La cantidad actual de comida en la piscifactoria.
     */
    public int getComidaActual() {
        return comidaActual;
    }

    /**
     * Establece la cantidad actual de comida en la piscifactoria.
     * @param comidaActual La nueva cantidad actual de comida en la piscifactoria.
     */
    public void setComidaActual(int comidaActual) {
        this.comidaActual = comidaActual;
    }

    /**
     * Obtiene la cantidad máxima de comida en la piscifactoria.
     * @return La cantidad máxima de comida en la piscifactoria.
     */
    public int getComidaMaxima() {
        return comidaMaxima;
    }

    /**
     * Obtiene la cantidad de tanques en la piscifactoria.
     * @return La cantidad de tanques en la piscifactoria.
     */
    public int getCantTanques(){
        int contador = 0;
        for (Tanque<? extends Pez> tanque : this.tanques){
            contador++;
        }
        return contador;
    }
    /**
     * Obtiene el espacio total disponible en la piscifactoria para tanques.
     * @return espacio total.
     */
     public int getEspacioTotal(){
        int espacio = this.getCantTanques()*this.obtenerCapacidadMaximaTanq();
        return espacio;
    }
    /**
     * Obtiene el número total de peces en la piscifactoria.
     * @return número total de peces.
     */
    public  int getPecesTotales(){
        int total=0;
        for (Tanque<? extends Pez> tanque : tanques){
            total+=tanque.getPeces().size();
        }
        return total;
    }
    /**
     * Obtiene el número total de peces alimentados en la piscifactoria.
     * @return número total de peces.
     */
    public  int getPecesAlimentadossTotales(){
        int total=0;
        for (Tanque<? extends Pez> tanque : tanques){
            total+=tanque.getPecesAlimentados();
        }
        return total;
    }


    /**
     * Obtiene el número total de peces vivos en la piscifactoria.
     * @return numero peces vivos.
     */
    public int getVivosTotales(){
        int vivos =0;
        for (Tanque<? extends Pez> tanque: tanques){
            vivos+=tanque.getPecesVivos();
        }
        return vivos;
    }

    public String rioOmar() {
        if (this instanceof IRio) {
            return "rio";
        } else {
            return "mar";
        }
    }

    /**
     * Obtiene la lista de tanques en la piscifactoria.
     *
     * @return Lista de tanques.
     */
    public List<Tanque<? extends Pez>> getTanques() {
        return tanques;
    }

    public void setTanques(ArrayList<Tanque<? extends Pez>> tanques) {
        this.tanques = tanques;
    }


}
