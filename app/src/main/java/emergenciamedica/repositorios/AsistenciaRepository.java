package emergenciamedica.repositorios;

import java.time.LocalDateTime;
import java.util.List;

import emergenciamedica.asistencias.Asistencia;

public interface AsistenciaRepository {
    
    void registrarAsistencia(Asistencia asistencia);
    List<Asistencia> buscarPorFechas (LocalDateTime fechaDesde, LocalDateTime fechaHasta);
    List<Asistencia> obtenerTodas();
}
