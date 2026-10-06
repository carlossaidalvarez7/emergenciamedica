package emergenciamedica.asistencias;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import emergenciamedica.Exceptions.FechasInvalidasException;
import emergenciamedica.Exceptions.RecursosFaltantesException;
import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Enfermero;
import emergenciamedica.personal.Medico;
import emergenciamedica.recursos.EstadoVehiculo;
import emergenciamedica.recursos.Vehiculo;

public class Asistencia{

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private String observaciones;
    private List<RegistroAsistencia> registros; // atributo para trabajarlo con la composicion
    private List<Enfermero> enfermeros; //atributo para la relacion de asociacion 
    private Vehiculo vehiculo; // atribuyp para ña relacion de asociacion con vehiculo 
    private Chofer chofer; // atribuot para la relacion de asociacion con chofer
    private Medico medico;

    public Asistencia(LocalDateTime fechaHoraInicio , LocalDateTime fechaHoraFin ,String observaciones, String accion, String descripcion, 
        Vehiculo vehiculo , Chofer chofer , Medico medico){

        if(fechaHoraFin.isBefore(fechaHoraInicio)){
            throw new FechasInvalidasException("Error de lógica: La fecha/hora de fin no puede ser anterior al inicio");
        }

        if(vehiculo == null || chofer == null || medico  == null){
            throw new RecursosFaltantesException("Error: Toda asistencia requiere un vehículo, un chofer y un médico asignados obligatoriamente");
        }

        if(vehiculo.getEstado() == EstadoVehiculo.EN_TALLER || vehiculo.getEstado() == EstadoVehiculo.EN_VIAJE){
            throw new IllegalArgumentException("El vehículo no se puede utilizar para la asistencia porque está en taller o en viaje");
        }

        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFin = fechaHoraFin;
        this.observaciones = observaciones;
        
        this.registros = new ArrayList<>();
        this.registros.add(new RegistroAsistencia(fechaHoraFin, accion, descripcion)); //composicion entre asistencian e historial
        
        this.enfermeros = new ArrayList<>();
        this.vehiculo  = vehiculo;
        this.chofer = chofer;
        this.medico = medico;
    
    }

    public void agregarEnfermero(Enfermero e){
        this.enfermeros.add(e);
    }

    public void agregarRegistro(RegistroAsistencia r){
        this.registros.add(r);
    }



    /*GETTERS*/
    public LocalDateTime getFechaHoraInicio(){ 
        return fechaHoraInicio; 
    }

    public LocalDateTime getFechaHoraFin(){ 
        return fechaHoraFin; 
    }

    public String getObservaciones(){ 
        return observaciones; 
    }

    public Vehiculo getVehiculo(){ 
        return vehiculo;
    }

    public Chofer getChofer(){ 
        return chofer; 
    }

    public Medico getMedico(){ 
        return medico; 
    }

    public List<RegistroAsistencia> getRegistros(){ 
        return this.registros; 
    }
    public List<Enfermero> getEnfermeros(){     
        return this.enfermeros; 
    }

    /*SETTERS*/
    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio){
        this.fechaHoraInicio = fechaHoraInicio; 
    }

    public void setFechaHoraFin(LocalDateTime fechaHoraFin){ 
        this.fechaHoraFin = fechaHoraFin; 
    }
    
    public void setObservaciones(String observaciones){ 
        this.observaciones = observaciones; 
    }

    public void setVehiculo(Vehiculo vehiculo){ 
    if(vehiculo == null){ throw new RecursosFaltantesException("..."); }
    if(vehiculo.getEstado() == EstadoVehiculo.EN_TALLER){ throw new IllegalArgumentException(""); }
    this.vehiculo = vehiculo; 
    }

    public void setChofer(Chofer chofer){ 
        this.chofer = chofer; 
    }

    public void setMedico(Medico medico){ 
        this.medico = medico; 
    }

}