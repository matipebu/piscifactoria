package SistemaRegistros;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TransPisc {
    private static TransPisc instancia;
    private String nombreArchivo;
    private BufferedWriter streamTrans = null;
    private TransPisc(String nombre)  {
        try {
            File ficherito = crearArchivoSiNoExiste(nombre);
            if(ficherito!=null){
                streamTrans = new BufferedWriter(new FileWriter(ficherito, true));
            }
        } catch (IOException e){

        }

    }

    public static TransPisc getInstance(String nome) {
        if (instancia == null) {
            instancia = new TransPisc(nome);
        }
        return instancia;
    }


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
}