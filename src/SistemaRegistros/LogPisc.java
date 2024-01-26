package SistemaRegistros;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LogPisc {
    private static LogPisc instancia;
    private String nombreArchivo;
    private static String nombreArchivoError;
    private BufferedWriter streamTrans = null;
    private LogPisc(String nombre)  {
        try {
            File ficherito = crearArchivoSiNoExiste(nombre);
            if(ficherito!=null){
                streamTrans = new BufferedWriter(new FileWriter(ficherito, true));
            }
        } catch (IOException e){

        }

    }

    public static LogPisc getInstance(String nome) {
        if (instancia == null) {
            instancia = new LogPisc(nome);
        }
        return instancia;
    }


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

    public void escribirEnArchivo(String mensaje) {
        try {
            if(streamTrans!= null){
                streamTrans.write(mensaje);
                streamTrans.flush();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }


    }
    private static String obtenerFechaHoraActual() {
        SimpleDateFormat formatoFechaHora = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date fechaHoraActual = new Date();
        return formatoFechaHora.format(fechaHoraActual);
    }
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