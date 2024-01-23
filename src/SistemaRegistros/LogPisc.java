package SistemaRegistros;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LogPisc {
    private static LogPisc instancia;
    private String nombreArchivo;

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
}
