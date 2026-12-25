package ec.edu.uce.camello.emparejamiento;

import java.util.Set;

public class CalculadoraDeAfinidad {

    public int puntosPorHabilidades(Set<String> pedidas, Set<String> propias) {
        long cumplidas = pedidas.stream().filter(propias::contains).count();
        long puntos = Math.round(40.0 * cumplidas / pedidas.size());
        return (int) Math.max(12, puntos);
    }

    public int puntosPorExperiencia(int trabajosTerminados) {
        if (trabajosTerminados == 0) {
            return 12;
        }
        return trabajosTerminados == 1 ? 20 : 25;
    }
}
