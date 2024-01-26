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
        // Código para configurar el nombre del archivo
        this.nombreArchivo = nombreArchivo;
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
        try {
            File archivo = new File(nombreArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (FileWriter escritor = new FileWriter(nombreArchivo, true)) {
            escritor.write(mensaje + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}