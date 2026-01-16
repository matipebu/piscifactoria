package Tanque;

import java.util.ArrayList;


import Monedero.Monedero;
import Peces.Pez;
import Piscifactoria.Piscifactoria;
import Simulador.Simulador;
import SistemaRegistros.TransPisc;
import Stats.Stats;
import propiedades.PecesDatos;

/**
 * La clase tanque representa el lugar en el que están los peces. Cada uno solo puede albergar un
 * único tipo de pez. Esta clase dispone de todos los métodos necesarios para la gestión de los peces desde la clase
 * piscifactoría, intentando conservar los nombres.
 */
public class Tanque<T extends Pez> {
    /**
     * Lista de peces en el tanque.
     */
    public ArrayList<T> peces;

    /**
     * Capacidad máxima de peces que puede albergar el tanque.
     */
    public int capacidadMax;


    public int pecesMuertos;
    /**
     * Nombre del tanque.
     */
    public String nombre;

    /**
     * Tipo de pez alojado en el tanque.
     */
    public  String tipo;

    /**
     * Total de monedas ganadas por la venta de peces.
     */
    private int totalMonedasGanadas;

    /**
     * Total de peces vendidos.
     */
    private int totalPecesVendidos;

    /**
     * Establece la capacidad máxima del tanque.
     * @param capacidadMax La nueva capacidad máxima del tanque.
     */
    public void setCapacidadMax(int capacidadMax) {
        this.capacidadMax = capacidadMax;
    }

    /**
     * Obtiene la capacidad máxima del tanque.
     * @return La capacidad máxima del tanque.
     */
    public int getCapacidadMax() {
        return capacidadMax;
    }

    /**
     * Constructor de la clase Tanque.
     * @param nombre El nombre del tanque.
     * @param capacidadMax La capacidad máxima de peces que puede albergar el tanque.
     */
    public Tanque(String nombre, int capacidadMax) {

        this.peces = new ArrayList<>();
        this.nombre = nombre;
        this.capacidadMax = capacidadMax;


    }

    public boolean completo(){
        if(this.peces.size()==this.capacidadMax){
            return true;
        }else {
            return false;
        }
    }

    /**
     * Calcula el porcentaje entre dos números.
     * @param numero1 El numerador.
     * @param numero2 El denominador.
     * @return El porcentaje calculado.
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
     * Muestra todos los datos del Tanque.
     */
    public void showStatus() {
        System.out.println("=============== Tanque " + this.nombre + "===============");

                System.out.println("Ocupacion: " + this.getPeces().size() + "/" + capacidadMax + "("+ (this.getPeces().size() / capacidadMax) * 100 + "%)");
                System.out.println("Peces vivos: " + this.getPecesVivos() + "/" + this.getPeces().size() + "("+ porcentaje(this.getCantPecesVivos(),this.getPeces().size()) + "%)");
                System.out.println("Peces alimentados: " + this.getPecesAlimentados() + "/" + this.getPecesVivos() + "("+ porcentaje(this.getPecesAlimentados(), this.getPecesVivos()) + "%)");
                System.out.println("Peces adultos: " + this.getPecesMaduros() + "/" + this.getPecesVivos() + "("+ porcentaje(this.getPecesMaduros(), this.getPecesVivos()) + "%)");
                System.out.println("Hembras/Machos: " + this.getMachos() + "/" + this.getHembras());
                System.out.println("Fertiles: " + this.getPecesFertiles() + "/" + this.getPecesVivos() + "("+ porcentaje(this.getPecesFertiles(),this.getPecesVivos()) + "%)");
    }

    /**
     * Muestra la información de todos los peces del Tanque.
     */
    public void showFishStatus() {
        for (T pez : peces) {
            pez.showStatus();
        }

    }


    /**
     * Simula el avance de un día en el tanque, actualizando el estado de los peces.
     * @param tanque El tanque actual.
     * @param piscifactoria La piscifactoria a la que pertenece el tanque.
     */
    public void nextDay(Tanque<? extends Pez> tanque, Piscifactoria piscifactoria) {
        for (T pez : peces) {
            pez.grow(tanque, piscifactoria);
            if (pez.isVida() && pez.getEdadOptima()) {
                PecesDatos datos = pez.getDatos();
                int precio = datos.getMonedas();
                Monedero.getInstance().vender(precio);
                Stats.getStats().registrarVenta(pez.getDatos().getNombre(), pez.getDatos().getMonedas());
                totalMonedasGanadas += precio;
                totalPecesVendidos++;
            }
        }
        Simulador.transPisc.escribirEnArchivo(totalMonedasGanadas + "Monedas ganadas por un total de "+ totalPecesVendidos );
    }


    /**
     * Elimina todos los peces.
     */
    public void limpiarPeces() {
        peces.clear();
    }

    /**
     * Realiza la reproducción de los peces en el tanque.
     * @param fertilidad Indica si los peces son fértiles.
     */
    public void reproduccion(boolean fertilidad) {
        boolean machoFertil = false;
        boolean hembraFertil = false;

        for (T pez : peces) {
            if (pez.isSexo() && pez.fertilidad) {
                machoFertil = true;
            } else if (!pez.isSexo() && pez.fertilidad) {
                hembraFertil = true;
                int cantHuevos= pez.getDatos().getHuevos();
                if(cantHuevos%2==0){
                    int machos = cantHuevos/2;
                    for (int i=0; i <= machos; i++){
                       // Pez pezChico = new Pez(true, pez.getDatos());
                    }
                }
            }

            if (machoFertil && hembraFertil) {
                System.out.println("Los peces se pueden reproducir");
                break;
            }
        }

        if (!machoFertil || !hembraFertil) {
            System.out.println("Los peces no se pueden reproducir");
        }
    }
    public boolean compararTipo(Pez p) {
        if (this.peces.size()==this.getCapacidadMax()) {
            return false;
        }
        if (peces.isEmpty()) {
            return true;
        }
        return peces.get(0).getClass() == p.getClass();
    }
    public void addFish(Pez pez){
        this.peces.add((T) pez);
    }
    public boolean checkSexoNextPez() {
        int pecesMachos = 0;
        int pecesHembras = 0;
        for (Pez pez : this.peces) {
            if (pez.isSexo()) {
                pecesMachos += 1;
            } else {
                pecesHembras += 1;
            }
        }
        return pecesMachos <= pecesHembras;
    }
     /**
     * Muestra información sobre la capacidad actual del tanque y el porcentaje de ocupación.
     * @param nombrePisc El nombre de la piscifactoria a la que pertenece el tanque.
     */
    public void showCapacity(String nombrePisc){
        System.out.println("Tanque " + this.nombre + " de la piscifactoria " + nombrePisc + " al " + (this.getPeces().size()/this.capacidadMax)*100 + "% de capacidad" + this.getPeces().size() + "/" + this.capacidadMax );
    }

    /**
     * Obtiene el tipo de pez alojado en el tanque.
     * @return El tipo de pez alojado en el tanque.
     */
      public String getTipoPezTank(){
            if(peces.isEmpty()){
                return "NO hay peces en el tanque";
            }
        return  peces.get(0).getDatos().getNombre();
    }
    /**
     * Obtiene la lista de peces en el tanque.
     * @return La lista de peces en el tanque.
     */
    public ArrayList<T> getPeces() {
        return peces;
    }
    /**
     * Establece la lista de peces en el tanque.
     * @param peces La nueva lista de peces en el tanque.
     */
    public void setPeces(ArrayList<T> peces) {
        this.peces = peces;
    }

    public Boolean contarSexo(){
        int machos=0;
        int hembras=0;
        for (Pez pez: peces){
            if(pez.isSexo()){
                machos++;
            }else {
                hembras++;
            }
        }
        if (machos>hembras){
            return false;
        }else {
            return true;
        }
    }
    /**
    * Obtiene la cantidad de peces vivos en el tanque.
    * @return La cantidad de peces vivos en el tanque.
     */
    public int getCantPecesVivos() {
        int contador = 0;
        for (T pez : peces) {
            if(pez.isVida()){
                contador++;
            }
        }
        return contador;
    }
    /**
     * Obtiene la cantidad de peces machos vivos en el tanque.
     * @return La cantidad de peces machos vivos en el tanque.
     */
    public int getMachos() {
        int getMachos = 0;
        for (T pez : peces) {
            if (pez.isSexo() && pez.isVida()) {
                getMachos++;
            }
        }
        return getMachos;
    }
    /**
     * Obtiene la cantidad de peces hembras vivas en el tanque.
     * @return La cantidad de peces hembras vivas en el tanque.
     */
    public int getHembras() {
        int getHembras = 0;
        for (T pez : peces) {
            if (!pez.isSexo() && pez.isVida()) {
                getHembras++;
            }
        }
        return getHembras;
    }

    /**
     * Obtiene la cantidad de peces vivos en el tanque.
     * @return La cantidad de peces vivos en el tanque.
     */
    public int getPecesFertiles() {
        int pecesFertiles = 0;
        for (T pez : peces) {
            if (pez.isFertilidad() == true) {
                pecesFertiles++;
            }
        }
        return pecesFertiles;
    }
    /**
     * Obtiene la cantidad de peces muertos en el tanque.
     * @return La cantidad de peces muertos en el tanque.
     */
    public int getPecesMuertos() {

        for (T pez : peces) {
            if (!pez.isVida()) {
                pecesMuertos++;
            }
        }
        return pecesMuertos;
    }
    public void borrarMuerto() {
        for (T pez : peces) {
            if (!pez.isVida()) {
                peces.remove(pez);
                break;
            }
        }
    }
    /**
     * Obtiene la cantidad de peces vivos en el tanque.
     * @return La cantidad de peces vivos en el tanque.
     */
    public int getPecesVivos() {
        int pecesVivos = 0;
        for (T pez : peces) {
            if (pez.isVida()) {
                pecesVivos++;
            }
        }
        return pecesVivos;
    }
    /**
     * Obtiene la cantidad de peces alimentados en el tanque.
     * @return peces alimentados en el tanque.
     */
    public int getPecesAlimentados() {
        int getPecesAlimentados = 0;
        for (T pez : peces) {
            if (pez.isAlimentado()) {
                getPecesAlimentados++;
            }
        }
        return getPecesAlimentados;
    }
    /**
     * Obtiene la cantidad de peces maduros en el tanque.
     * @return peces maduros en el tanque.
     */
    public int getPecesMaduros() {
        int getPecesMaduros = 0;
        for (T pez : peces) {
            if (pez.verificarMadurez()) {
                getPecesMaduros++;
            }
        }
        return getPecesMaduros;
    }
    /**
     * Obtiene el nombre del tanque.
     * @return nombre del tanque.
     */
    public String getNombre() {
        return nombre;
    }
    /**
     * Establece el nombre del tanque.
     * @param nombre nombre del tanque.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean getSiguienteSexo() {
        if(getHembras() < getMachos() || getHembras()==getMachos()){
            return false;
        }else {
            return true;
        }
    }
}
