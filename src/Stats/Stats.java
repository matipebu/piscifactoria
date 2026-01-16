package Stats;

import estadisticas.Estadisticas;
import propiedades.AlmacenPropiedades;

/**
 * La clase Stats proporciona acceso a las estadísticas del juego, incluidos los peces implementados.
 */
public class Stats {


    /**
     * Los peces que se encuentran implementados actualmente en el juego y que se registran en las estadisticas
     */
    private static String pecesImplementados[] = {AlmacenPropiedades.TILAPIA_NILO.getNombre(),
                                                  AlmacenPropiedades.LUCIO_NORTE.getNombre(),
                                                  AlmacenPropiedades.CORVINA.getNombre(),
                                                  AlmacenPropiedades.SALMON_CHINOOK.getNombre(),
                                                  AlmacenPropiedades.PEJERREY.getNombre(),
                                                  AlmacenPropiedades.LENGUADO_EUROPEO.getNombre(),
                                                  AlmacenPropiedades.CABALLA.getNombre(),
                                                  AlmacenPropiedades.SARGO.getNombre(),
                                                  AlmacenPropiedades.ROBALO.getNombre(),
                                                  AlmacenPropiedades.ARENQUE_ATLANTICO.getNombre(),
                                                  AlmacenPropiedades.LUBINA_EUROPEA.getNombre(),
                                                  AlmacenPropiedades.SALMON_ATLANTICO.getNombre()};
    /**
     * Instancia única que gestiona las estadísticas del juego.
     */
    private static Estadisticas stats = new Estadisticas(pecesImplementados);

    /**
     * Instancia única de la clase Stats.
     */
    private static Stats instancia = null;

    /**
     * Constructor privado para la clase Stats. Inicializa las estadísticas con los peces implementados.
     */
    private Stats() {
        stats = new Estadisticas(pecesImplementados);
    }

    /**
     * Obtiene la instancia única de la clase Stats. Si no existe, crea una nueva instancia.
     *
     * @return Instancia única de la clase Stats.
     */
    public static Stats getInstancia() {
        if (instancia == null) {
            instancia = new Stats();
        }
        return instancia;
    }



    public static Estadisticas getStats() {
        return stats;
    }
    public static String[] getPecesImplementados() {
        return pecesImplementados;
    }

    public static void setPecesImplementados(String[] pecesImplementados) {
        Stats.pecesImplementados = pecesImplementados;
    }
}
