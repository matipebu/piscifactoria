package Peces;

import java.util.Random;

import Almacen.AlmacenCentral;
import Piscifactoria.Piscifactoria;
import Tanque.Tanque;
import propiedades.PecesDatos;

/**
 * Clase abstracta que representa a un pez.
 */
public abstract class Pez {
    /**
     * Edad del pez en días.
     */
    protected int edad = 0;

    /**
     * Sexo del pez (true para macho, false para hembra).
     */
    protected boolean sexo;

    /**
     * Indica si el pez es fértil.
     */
    public boolean fertilidad;

    /**
     * Estado de vida del pez (true para vivo, false para muerto).
     */
    protected boolean vida;

    /**
     * Estado de alimentación del pez (true si está alimentado, false si no lo está).
     */
    protected boolean alimentado;

    /**
     * Datos del pez almacenados en la librería.
     */
    protected PecesDatos datos;

    /**
     * Indica si el pez es maduro.
     */
    protected boolean maduro;


    /**
     * Ciclo de reproducción del pez.
     */
    protected int ciclo;



    protected boolean reproducido;


    
    /** Método abstracto para que los subclases implementen la lógica de alimentación.
     * @param tanque
     * @param piscifactoria
     */
    public abstract void comer(Tanque<? extends Pez> tanque, Piscifactoria piscifactoria);
    
    /**
     * Constructor de la clase Pez.
     * @param sexo El sexo del pez (true --> macho, false --> hembra).
     * @param datos Los datos del pez en la libreria.
     */
    public Pez(boolean sexo, PecesDatos datos, boolean maduro) {
        this.edad = 0;
        this.vida = true;
        this.sexo = sexo;
        this.datos = datos;
        this.maduro = maduro;
        this.reproducido= false;
    }

    public Pez(PecesDatos datos, int edad, boolean sexo, boolean vivo) {
        this.edad = edad;
        this.vida = vivo;
        this.sexo = sexo;
        this.datos = datos;
        this.maduro = false;
        this.reproducido= false;
    }

    /**
     * Constructor de la clase Pez.
     *
     * @param datos  Los datos del pez en la librería.
     * @param maduro Indica si el pez es maduro o no.
     */
    public Pez(PecesDatos datos, boolean maduro) {
        this.edad = 0;
        this.sexo = false;
        this.vida = true;
        this.datos = datos;
        this.maduro = maduro;
        this.reproducido= false;
    }
     /**
     * Muestra todos los datos del pez.
     */
    public void showStatus() {
        System.out.println("---------------" + this.datos.getNombre() + "---------------");
        System.out.println("Edad " + edad + "dias");
        System.out.println("Sexo: " + sexo);
        if(alimentado == true){
            System.out.println("Alimentado: Si");
        } else {
            System.out.println("Alimentado: No");
        }

        if (fertilidad == true) {
            System.out.println("Fertilidad: Si");
        } else {
            System.out.println("Fertilidad: No");
        };

        if(vida == true){
            System.out.println("Vivo: Si");
        } else {
            System.out.println("Vivo: No");
        }

        if (edad > 5){
            System.out.println("Adulto: Si");
        }else{
            System.out.println("Adulto: No");
        }
    }

   
   
    /**
     * Comprueba si el pez es maduro.
     * @return true --> maduro, false en caso contrario.
     */
    public boolean verificarMadurez(){
        if (this.edad >= datos.getMadurez()){
            return true;
        }else{
            return false;
        }
    }

    /**
     * Obtiene si el pez está en su edad óptima.
     * @return true si el pez está en su edad óptima, false en caso contrario.
     */
    public boolean getEdadOptima(){
        if (this.edad == datos.getOptimo()){
            return true;
        }else{
            return false;
        }
    }


    /**
     * Método que comprobar si un pez esta alimentado.
     * @param comida Cantidad de comida restante.
     */
    public void comprobarComida(int comida){
            if (comida == 0){
            alimentado=false;
        }else{
            alimentado=true;
        }
             
    }

    
    /**
     * Método que permite al pez crecer. Se alimenta, aumenta su edad y se comprueba la fertilidad y su madurez.
     * @param tanque El tanque en el que se encuentra el pez.
     * @param piscifactoria La piscifactoria a la que pertenece el tanque.
     */
    public void grow(Tanque<? extends Pez> tanque, Piscifactoria piscifactoria ) {
        Random random = new Random();

        if (this.vida) {
            comer(tanque, piscifactoria);

            // Verificar probabilidad de muerte antes de la madurez
            if (!verificarMadurez() && random.nextDouble() < 0.05) {
                this.vida = false; // El 5% de probabilidad de morir
            } else {
                // Resto de la lógica cuando no muere
                if (!this.alimentado && random.nextBoolean()) {
                    this.vida = false;
                } else {
                    this.edad++;
                }

                if (verificarMadurez()) {
                    this.maduro=true;
                    this.ciclo--;
                }

                if (this.ciclo <= 0) {
                    this.fertilidad = true;
                } else {
                    this.fertilidad = false;
                }
            }
        }

        this.alimentado = false;
    }

    
   /**
     * Reinicia las propiedades del pez a sus valores iniciales.
     */  
    public void reset() {
        this.edad = 0;
        this.fertilidad = false;
        this.vida = true;
        this.alimentado = false;


    }
    /**
     * Obtiene el estado de fertilidad del pez.
     * @return true --> fértil, false si no lo es.
     */
     public boolean isFertilidad() {
        return fertilidad;
    }

    /**
     * Establece el estado de fertilidad del pez.
     * @return true --> fértil, false si no lo es.
     */
    public void setFertilidad(boolean fertilidad) {
        this.fertilidad = fertilidad;
    }
    
    /**
     * Obtiene el estado de alimentación del pez.
     * @return true --> alimentado, false si no lo está
     */
    public boolean isAlimentado() {
        return alimentado;
    }

    /**
     * Establece el estado de alimentación del pez.
     * @return true --> alimentado, false si no lo está.
     */
    public void setAlimentado(boolean alimentado) {
        this.alimentado = alimentado;
    }

     /**
     * Obtiene el estado de vida del pez.
     * @return true --> vivo, false si no está vivo.
     */
    public boolean isVida() {
        return vida;
    }
    /**
     * Establece el estado de vida del pez.
     * @param vida true si el pez está vivo, false en caso contrario.
     */
    public void setVida(boolean vida) {
        this.vida = vida;
    }

     /**
     * Obtiene el sexo del pez.
     * @return true --> macho, false --> hembra.
     */
      public boolean isSexo() {
        return sexo;
    }
    /**
     * Establece el sexo del pez.
     * @return true --> macho, false --> hembra.
     */
    public void setSexo(boolean sexo) {
        this.sexo = sexo;
    }
     /**
     * Obtiene los datos de la librería del pez.
     * @return
     */
    public PecesDatos getDatos() {
        return datos;
    }


    /**
     *  Establece los datos de la librería del pez.
     * @param datos datos del pez
     */
    public void setDatos(PecesDatos datos) {
        this.datos = datos;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }
    public boolean isMaduro() {
        return maduro;
    }

    public void setMaduro(boolean maduro) {
        this.maduro = maduro;
    }

    public boolean isReproducido() {
        return reproducido;
    }

    public void setReproducido(boolean reproducido) {
        this.reproducido = reproducido;
    }

}
