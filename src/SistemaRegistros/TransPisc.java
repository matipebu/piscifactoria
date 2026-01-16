package SistemaRegistros;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;


/**
 * La clase TransPisc proporciona funcionalidades para la gestión de archivos de transcripciones.
 */
public class TransPisc {
    /**
     * Instancia única de la clase TransPisc.
     */
    private static TransPisc instancia;

    /**
     * Flujo de escritura para el archivo de transcripciones.
     */
    private BufferedWriter streamTrans = null;


    /**
     * Constructor privado para la clase TransPisc.
     *
     * @param nombre Nombre del archivo de transcripciones.
     */
    private TransPisc(String nombre)  {
        try {
            File ficherito = crearArchivoSiNoExiste(nombre);
            if(ficherito!=null){
                streamTrans = new BufferedWriter(new FileWriter(ficherito, true));
            }
        } catch (IOException e){

        }

    }

    /**
     * Obtiene una instancia única de la clase TransPisc.
     *
     * @param nome Nombre del archivo de transcripciones.
     * @return Instancia única de la clase TransPisc.
     */
    public static TransPisc getInstance(String nome) {
        if (instancia == null) {
            instancia = new TransPisc(nome);
        }
        return instancia;
    }

    /**
     * Crea un archivo de transcripciones si no existe.
     *
     * @param nombre Nombre del archivo de transcripciones.
     * @return Referencia al archivo creado o existente.
     */
    private File crearArchivoSiNoExiste(String nombre) {
        File savesDirectory = new File("trascripciones");
        File archivo=null;
        try {
            savesDirectory.mkdir();
            archivo = new File("trascripciones/" +  nombre + ".tr");
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return archivo;

    }

    /**
     * Escribe un mensaje en el archivo de transcripciones.
     *
     * @param mensaje Mensaje a escribir en el archivo.
     */
    public void escribirEnArchivo(String mensaje) {
        try {
            if (streamTrans != null) {
                streamTrans.write(mensaje + System.lineSeparator());
                streamTrans.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}