package emergenciamedica.asistencias;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Enfermero;
import emergenciamedica.personal.Medico;
import emergenciamedica.recursos.Vehiculo;

public class Asistencia {

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private String observaciones;

    private List<Historial> historial; // atributo para trabajarlo con la composicion
    
    private List<Enfermero> enfermero; //atributo para la relacion de asociacion 
    
    private Vehiculo vehiculo; // atribuyp para ña relacion de asociacion con vehiculo 
    
    private Chofer chofer; // atribuot para la relacion de asociacion con chofer
    
    private Medico medico;

    public Asistencia(LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin,String observaciones,
         Vehiculo vehiculo, Chofer chofer, Medico medico) 
        {
        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFin = fechaHoraFin;
        this.observaciones = observaciones;
        this.historial = new ArrayList<>();
        this.historial.add(new Historial(fechaHoraFin, observaciones, observaciones)); //composicion entre asistencian e historial
        this.enfermero = new ArrayList<>();
        this.vehiculo  = vehiculo;
        this.chofer = chofer;
        this.medico = medico;
    }
}