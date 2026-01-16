package Helper;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Gestiona la obtenciÃ³n de datos por parte del usuario.
 * @author AdriÃ¡n
 */
public final class InputHelper {
    /** El <code>Scanner</code> de entrada */
    private static Scanner sc = new Scanner(System.in);

    /**
     * Solicita al usuario una opciÃ³n numÃ©rica dentro de un rango
     * @param min La opciÃ³n mÃ­nima.
     * @param max La opciÃ³n mÃ¡xima.
     * @return La opciÃ³n seleccionada por el usuario dentro del rango permitido.
     */
    public static int inputOption(int min, int max)
    {
        return inputOption(min, max, "Introduzca un valor entre " + min + " y " + max + ".");
    }

    /**
     * Solicita al usuario una opciÃ³n numÃ©rica en un rango desde 0 a un mÃ¡ximo.
     * @param max La opciÃ³n mÃ¡xima.
     * @return La opciÃ³n seleccionada por el usuario dentro del rango permitido.
     */
    public static int inputOption(int max)
    {
        return inputOption(0, max, "Introduzca un valor entre 0 y " + max + ".");
    }

    /**
     * Solicita al usuario una opciÃ³n numÃ©rica en un rango desde 0 a un mÃ¡ximo.
     * @param max La opciÃ³n mÃ¡xima.
     * @param err El texto de error a mostrar.
     * @return La opciÃ³n seleccionada por el usuario dentro del rango permitido.
     */
    public static int inputOption(int max, String err)
    {
        return inputOption(0, max, err);
    }

    /**
     * Solicita al usuario una opciÃ³n numÃ©rica dentro de un rango
     * @param min La opciÃ³n mÃ­nima.
     * @param max La opciÃ³n mÃ¡xima.
     * @param err El texto de error a mostrar.
     * @return La opciÃ³n seleccionada por el usuario dentro del rango permitido.
     */
    public static int inputOption(int min, int max, String err)
    {
        int op = Integer.MIN_VALUE;
        while(op == Integer.MIN_VALUE) {
            try {
                op = sc.nextInt();
                if(op < min || op > max)
                {
                    System.out.println(err);
                    op = Integer.MIN_VALUE;
                }
            }catch(InputMismatchException ex){
                System.out.println(err);
                op = Integer.MIN_VALUE;
                sc.next();
            }
        }
        sc.nextLine();
        return op;
    }

    public static String inputOption() {

        return sc.nextLine();
    }

    public static int inputIntOption() {

        return sc.nextInt();
    }
    /**
     * Solicita al usuario una opción numÃ©rica dentro de un rango mÃ¡s las aÃ±adidas
     * @param min La opciÃ³n mÃ­nima.
     * @param max La opciÃ³n mÃ¡xima.
     * @param extra Los valores aÃ±adidos.
     * @return La opciÃ³n seleccionada por el usuario dentro del rango permitido.
     */
    public static int inputMenu(int min, int max, int[] extra)
    {
        return inputMenu(min, max, extra, "Introduzca un valor entre " + min + " y " + max + ".");
    }

    /**
     * Solicita al usuario una opciÃ³n numÃ©rica desde 0 a un mÃ¡ximo dado mÃ¡s las aÃ±adidas
     * @param max La opciÃ³n mÃ¡xima.
     * @param extra Los valores aÃ±adidos.
     * @return La opciÃ³n seleccionada por el usuario dentro del rango permitido.
     */
    public static int inputMenu(int max, int[] extra)
    {
        return inputMenu(0, max, extra, "Introduzca un valor entre 0 y " + max + ".");
    }

    /**
     * Solicita al usuario una opciÃ³n numÃ©rica desde 0 a un mÃ¡ximo dado mÃ¡s las aÃ±adidas
     * @param max La opciÃ³n mÃ¡xima.
     * @param extra Los valores aÃ±adidos.
     * @param err El texto de error a mostrar.
     * @return La opciÃ³n seleccionada por el usuario dentro del rango permitido.
     */
    public static int inputMenu(int max, int[] extra, String err)
    {
        return inputMenu(0, max, extra, err);
    }

    /**
     * Solicita al usuario una opciÃ³n numÃ©rica dentro de un rango mÃ¡s las aÃ±adidas
     * @param min La opciÃ³n mÃ­nima.
     * @param max La opciÃ³n mÃ¡xima.
     * @param extra Los valores aÃ±adidos.
     * @param err El texto de error a mostrar.
     * @return La opciÃ³n seleccionada por el usuario dentro del rango permitido.
     */
    public static int inputMenu(int min, int max, int[] extra, String err)
    {
        int op = Integer.MIN_VALUE;
        while(op == Integer.MIN_VALUE) {
            try {
                op = sc.nextInt();
                if((op < min || op > max) && !inExtra(extra, op))
                {
                    System.out.println(err);
                    op = Integer.MIN_VALUE;
                }
            }catch(InputMismatchException ex){
                System.out.println(err);
                op = Integer.MIN_VALUE;
                sc.next();
            }
        }
        sc.nextLine();
        return op;
    }

    /**
     * Verifica si existe el valor.
     * @param extra El conjunto de valores.
     * @param op El valor a buscar
     * @return Si el valor existe.
     */
    private static boolean inExtra(int[] extra, int op)
    {
        for(int v : extra)
        {
            if(v == op)
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Cierra el <code>Scanner</code>.
     */
    public static void close()
    {
        InputHelper.sc.close();
    }
}
