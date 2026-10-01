package emergenciamedica.asistencias;

import java.time.LocalDateTime;

public class Solicitud {

    private LocalDateTime fechaHora;
    private String motivo;
    private String ubicacion;
    private String prioridad;
    private EstadoSolicitud estado;
    private Asistencia asistencia;


    public Solicitud(LocalDateTime fechaHora, String motivo, String ubicacion, String prioridad,EstadoSolicitud estado) {
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.ubicacion = ubicacion;
        this.prioridad = prioridad;
        this.estado = estado;
        this.asistencia = null;
    }


}