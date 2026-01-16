package SistemaRegistros;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
/**
 * La clase LogPisc se utiliza para realizar registros (logs) de eventos en archivos de registro.
 * Proporciona métodos para la creación y escritura en archivos de registro.
 */
public class LogPisc {
    /** Instancia única de la clase LogPisc (patrón Singleton). */
    private static LogPisc instancia;

    /** Nombre del archivo de registro de errores. */
    private static String nombreArchivoError;

    /** Stream de escritura para el archivo de registro principal. */
    private BufferedWriter streamTrans = null;

    /**
     * Constructor privado de la clase LogPisc.
     *
     * @param nombre Nombre del archivo de registro principal.
     */
    private LogPisc(String nombre)  {
        try {
            File ficherito = crearArchivoSiNoExiste(nombre);
            if(ficherito!=null){
                streamTrans = new BufferedWriter(new FileWriter(ficherito, true));
            }
        } catch (IOException e){

        }

    }

    /**
     * Obtiene la instancia única de la clase LogPisc utilizando el patrón Singleton.
     *
     * @param nome Nombre del archivo de registro principal.
     * @return Instancia única de la clase LogPisc.
     */
    public static LogPisc getInstance(String nome) {
        if (instancia == null) {
            instancia = new LogPisc(nome);
        }
        return instancia;
    }

    /**
     * Crea un archivo de registro si no existe y devuelve el objeto File correspondiente.
     *
     * @param nombre Nombre del archivo de registro.
     * @return Objeto File del archivo de registro.
     */
    private File crearArchivoSiNoExiste(String nombre) {
        File savesDirectory = new File("Log");
        File archivo=null;
        try {
            savesDirectory.mkdir();
            archivo = new File("Log/" +  nombre + ".log");
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return archivo;

    }

    /**
     * Escribe un mensaje en el archivo de registro principal.
     *
     * @param mensaje Mensaje a escribir en el archivo de registro.
     */
    public void escribirEnArchivo(String mensaje) {
        try {
            if(streamTrans!= null){
                streamTrans.write(mensaje + System.lineSeparator());
                streamTrans.flush();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }


    }

    /**
     * Obtiene la fecha y hora actuales en el formato "yyyy-MM-dd HH:mm:ss".
     *
     * @return Fecha y hora actuales en formato de cadena.
     */
    private static String obtenerFechaHoraActual() {
        SimpleDateFormat formatoFechaHora = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date fechaHoraActual = new Date();
        return formatoFechaHora.format(fechaHoraActual);
    }

    /**
     * Crea el archivo de registro de errores.
     */
    public static void crearArchivoErrores() {
        String nombreArchivoErrores = "0_errors";
        nombreArchivoError = "Log" + File.separator + nombreArchivoErrores + ".log";

        File archivoErrores = new File(nombreArchivoError);

        try {
            if (archivoErrores.createNewFile()) {
                System.out.println("Archivo de errores creado: " + archivoErrores.getName());
            } else {
                System.out.println("El archivo de errores ya existe.");
            }
        } catch (IOException e) {
            System.err.println("Error al crear el archivo de errores: " + e.getMessage());
        }
    }

    /**
     * Escribe un mensaje en el archivo de registro de errores.
     *
     * @param mensaje Mensaje de error a escribir en el archivo de registro de errores.
     */
    public static void escribirEnArchivoErrores(String mensaje) {
        crearArchivoErrores(); // Asegúrate de que el archivo de errores esté creado

        try (FileWriter escritor = new FileWriter(nombreArchivoError, true)) {
            String fechaHora = obtenerFechaHoraActual();
            String mensajeConFecha = "[" + fechaHora + "] " + mensaje;
            escritor.write(mensajeConFecha + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}