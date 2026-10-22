package emergenciamedica.repositorios;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import emergenciamedica.asistencias.Asistencia;
import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.FechasInvalidasException;

public class AsistenciaRepositoryEnMemoria   implements AsistenciaRepository {
    
    private List<Asistencia> asistencias;

    public AsistenciaRepositoryEnMemoria(){ 
        this.asistencias = new ArrayList<>();
    }

    @Override 
    public void registrarAsistencia(Asistencia asistencia){
        if (asistencia == null){
            throw new DatoObligatorioFaltanteException("la asistencia a registrar no puede ser nula");
        }
        this.asistencias.add(asistencia);
    }

    @Override 
    public List<Asistencia> buscarPorFechas(LocalDateTime fechaDesde, LocalDateTime fechasHasta){
        if(fechaDesde == null || fechasHasta == null){
            throw new DatoObligatorioFaltanteException("las fechas del intervalo de búsqueda son obligatorias");
        }

        if(fechaDesde.isAfter(fechasHasta) || fechasHasta.isBefore(fechaDesde)){
            throw new FechasInvalidasException("la fecha desde no puede ser posterior a la fecha hasta");
        }

        List<Asistencia> resultado = new ArrayList<>();
        for(Asistencia a : this.asistencias ){
            LocalDateTime fecha = a.getFechaHoraInicio();
            if(!fecha.isBefore(fechaDesde) && !fecha.isAfter(fechasHasta)){
                resultado.add(a);
            }
        }
        return resultado;
    }

    @Override 
    public List<Asistencia> obtenerTodas(){
        return new ArrayList<>(this.asistencias);
    }   
}
