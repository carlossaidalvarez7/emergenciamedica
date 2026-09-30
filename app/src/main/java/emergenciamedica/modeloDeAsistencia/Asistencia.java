package emergenciamedica.modeloDeAsistencia;

import java.time.LocalDateTime;

public class Asistencia {

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private String tipoAsistencia;
    private String observaciones;
    private Historial historial; // atributo para trabajarlo con la composicion



    public Asistencia(LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin, String tipoAsistencia,String observaciones,
        Historial historial) 
        {
        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFin = fechaHoraFin;
        this.tipoAsistencia = tipoAsistencia;
        this.observaciones = observaciones;
        this.historial = new Historial(fechaHoraFin, "Registro Inicial", observaciones); //composicion entre asistencian e historial
    }
}