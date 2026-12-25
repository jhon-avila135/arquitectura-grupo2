package ec.edu.uce.camello.emparejamiento;

import java.util.HashMap;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ExperienciaRepositorio {

    private final JdbcTemplate jdbcTemplate;

    public ExperienciaRepositorio(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Map<String, Integer> terminadosPorCategoria(long estudianteId) {
        Map<String, Integer> terminados = new HashMap<>();
        jdbcTemplate.query("""
                SELECT categoria, cantidad
                FROM experiencia
                WHERE estudiante_id = ?
                """, fila -> {
            terminados.put(fila.getString("categoria"), fila.getInt("cantidad"));
        }, estudianteId);
        return terminados;
    }
}
