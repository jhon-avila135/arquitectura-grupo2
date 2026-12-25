package ec.edu.uce.camello.emparejamiento;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.jupiter.api.Test;

class CalculadoraDeAfinidadTest {

    private final CalculadoraDeAfinidad calculadora = new CalculadoraDeAfinidad();

    private final Set<String> habilidadesDeDani = Set.of(
            "Computadoras", "Páginas web", "Excel", "Bases de datos");

    @Test
    void daCuarentaSiTieneTodasLasHabilidades() {
        assertThat(puntos(Set.of("Páginas web"))).isEqualTo(40);
    }

    @Test
    void daLaMitadSiTieneLaMitad() {
        assertThat(puntos(Set.of("Computadoras", "Redes"))).isEqualTo(20);
    }

    @Test
    void redondeaAlEnteroMasCercano() {
        assertThat(puntos(Set.of("Computadoras", "Excel", "Redes"))).isEqualTo(27);
    }

    @Test
    void daDoceComoMinimo() {
        assertThat(puntos(Set.of("Fotografía"))).isEqualTo(12);
    }

    @Test
    void laExperienciaSubeConLosTrabajosTerminados() {
        assertThat(calculadora.puntosPorExperiencia(0)).isEqualTo(12);
        assertThat(calculadora.puntosPorExperiencia(1)).isEqualTo(20);
        assertThat(calculadora.puntosPorExperiencia(2)).isEqualTo(25);
        assertThat(calculadora.puntosPorExperiencia(7)).isEqualTo(25);
    }

    private int puntos(Set<String> pedidas) {
        return calculadora.puntosPorHabilidades(pedidas, habilidadesDeDani);
    }
}
