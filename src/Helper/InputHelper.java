package Helper;

public class InputHelper {

    // Método para comprobar si el dato es de tipo int
    public static boolean comprobarInt(Object dato) {
        try {
            Integer.parseInt(dato.toString());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Método para comprobar si el dato es de tipo String
    public static boolean comprobarString(Object dato) {
        return dato instanceof String;
    }

    // Método para comprobar si el dato está en el rango especificado
    public static boolean comprobarRango(Object dato, int rangoInicio, int rangoFin) {
        if (comprobarInt(dato)) {
            int valor = Integer.parseInt(dato.toString());
            return valor >= rangoInicio && valor <= rangoFin;
        }else{
            System.out.println("Número fuera de rango.");
            return false;
        }

    }
}
