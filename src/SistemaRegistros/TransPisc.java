package SistemaRegistros;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TransPisc {
    private static TransPisc instancia;
    private String nombreArchivo;

    private TransPisc() {
    }

    public static TransPisc getInstance() {
        if (instancia == null) {
            instancia = new TransPisc();
        }
        return instancia;
    }

    public void setNombreArchivo(String nombreArchivo) {
        // Especifica la carpeta donde se almacenarán los archivos de transcripción
        String carpetaTranscripciones = "transcripciones";
        File carpeta = new File(carpetaTranscripciones);

        // Verifica si la carpeta existe, si no, la crea
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        // Establece el nombre del archivo con la ruta de la carpeta
        this.nombreArchivo = carpetaTranscripciones + File.separator + nombreArchivo + ".tr";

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
