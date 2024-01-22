package SistemaRegistros;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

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
        // Especifica la ruta de la carpeta donde se almacenarán los archivos de registro
        String carpetaLogs = "logs";  // Puedes cambiar esto a "transcripciones" u otro nombre si lo deseas
        File carpeta = new File(carpetaLogs);

        // Verifica si la carpeta existe, si no, la crea
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        // Establece el nombre del archivo con la ruta de la carpeta
        this.nombreArchivo = carpetaLogs + File.separator + nombreArchivo + ".log";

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
            escritor.write(mensaje + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
