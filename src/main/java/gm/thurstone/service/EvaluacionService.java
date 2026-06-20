package gm.thurstone.service;

import gm.thurstone.model.Evaluacion;
import gm.thurstone.model.ResultadoArea;
import gm.thurstone.model.ResultadoEvaluacion;
import gm.thurstone.repository.EvaluacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Persiste en la base de datos cada test completado: una fila en
 * {@code evaluacion_beta} con la fecha, la duración y las dos áreas principales,
 * más una fila por área en {@code resultado_evaluacion_beta} con el perfil
 * completo. A diferencia del proyecto final, la beta es anónima (sin evaluado,
 * psicólogo ni clave de acceso), por lo que cada envío válido crea una
 * evaluación nueva. Usa tablas propias (sufijo {@code _beta}) para convivir en
 * la misma base que el proyecto final sin colisionar con sus tablas.
 */
@Service
public class EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionService(EvaluacionRepository evaluacionRepository) {
        this.evaluacionRepository = evaluacionRepository;
    }

    @Transactional
    public Evaluacion guardar(List<ResultadoArea> resultados, Duration duracion) {
        Evaluacion evaluacion = Evaluacion.builder()
                .fecha(LocalDateTime.now())
                .duracionSegundos(duracion == null || duracion.isZero() ? null : duracion.toSeconds())
                .areaPrimaria(resultados.isEmpty() ? null : resultados.get(0).area())
                .areaSecundaria(resultados.size() > 1 ? resultados.get(1).area() : null)
                .build();

        for (int i = 0; i < resultados.size(); i++) {
            ResultadoArea r = resultados.get(i);
            ResultadoEvaluacion fila = ResultadoEvaluacion.builder()
                    .posicion(i + 1)
                    .area(r.area())
                    .puntaje(r.puntaje())
                    .porcentaje(r.porcentaje())
                    .carreras(r.carreras())
                    .build();
            evaluacion.agregarResultado(fila);
        }

        return evaluacionRepository.save(evaluacion);
    }
}
