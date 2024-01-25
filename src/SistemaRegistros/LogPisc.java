package SistemaRegistros;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LogPisc {
    private static LogPisc instancia;
    private String nombreArchivo;
    private String nombreArchivoError;


    private LogPisc() {
    }

    public static LogPisc getInstance() {
        if (instancia == null) {
            instancia = new LogPisc();
        }
        return instancia;
    }

    public void setNombreArchivo(String nombreArchivo) {
        // Especifica la carpeta donde se almacenarán los archivos de registro
        String carpetaRegistros = "Log";
        File carpeta = new File(carpetaRegistros);

        // Verifica si la carpeta existe, si no, la crea
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        // Establece el nombre del archivo con la ruta de la carpeta
        this.nombreArchivo = carpetaRegistros + File.separator + nombreArchivo + ".log";

        // Crea el archivo si no existe
        crearArchivoSiNoExiste();
    }

    private void crearArchivoSiNoExiste() {
        try {
            File archivo = new File(nombreArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void escribirEnArchivo(String mensaje) {
        try (FileWriter escritor = new FileWriter(nombreArchivo, true)) {
            String fechaHora = obtenerFechaHoraActual();
            String mensajeConFecha = "[" + fechaHora + "] " + mensaje;
            escritor.write(mensajeConFecha + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String obtenerFechaHoraActual() {
        SimpleDateFormat formatoFechaHora = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date fechaHoraActual = new Date();
        return formatoFechaHora.format(fechaHoraActual);
    }
    public void crearArchivoErrores() {
        String nombreArchivoErrores = "0_errors";
        this.nombreArchivoError = "Log" + File.separator + nombreArchivoErrores + ".log";

        File archivoErrores = new File(this.nombreArchivoError);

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
    public void escribirEnArchivoErrores(String mensaje) {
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
