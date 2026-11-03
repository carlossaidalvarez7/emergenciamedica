package emergenciamedica.asistencias;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.FechasInvalidasException;
import emergenciamedica.exceptions.RecursosFaltantesException;
import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Enfermero;
import emergenciamedica.personal.Medico;
import emergenciamedica.recursos.EstadoVehiculo;
import emergenciamedica.recursos.Vehiculo;

public class Asistencia{

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private String tipoAtencion;
    private String diagnostico;
    private Solicitud solicitud;
    
    private Vehiculo vehiculo; // atribuyp para ña relacion de asociacion con vehiculo
    private Chofer chofer; // atribuot para la relacion de asociacion con chofer
    private Medico medico;
    private List<Enfermero> enfermeros; //atributo para la relacion de asociacion

    private List<RegistroAsistencia> registros; // atributo para trabajarlo con la composicion
    
    public Asistencia(LocalDateTime fechaHoraInicio , String descripcionInicial){
        if (fechaHoraInicio == null) {
            throw new DatoObligatorioFaltanteException("La fecha de inicio es obligatoria.");
        }

        this.fechaHoraInicio= fechaHoraInicio;
        this.enfermeros = new ArrayList<>();
        this.registros = new ArrayList<>();

        // registro inicial del historiall
        this.registros.add(new RegistroAsistencia(fechaHoraInicio, " Iniciada", descripcionInicial)); //composicion entre asistencian e historial
    
    }

    public void asignarRecursos(Medico unMedico , Vehiculo unVehiculo, Enfermero unEnfermero, Chofer unChofer){
        if(unMedico == null || unVehiculo == null || unChofer  == null || unEnfermero == null){
            throw new RecursosFaltantesException("se requiere obligatoriamente: movil, chofer y medico ");
        }

        if (!unVehiculo.estaDisponible()) {
             throw new RecursosFaltantesException("El vehículo ya se encuentra ocupado");
        }
        if (!unMedico.estaDisponible()) {
            throw new RecursosFaltantesException("El médico ya se encuentra ocupado");
        }
        if (!unChofer.estaDisponible()) {
            throw new RecursosFaltantesException("El chofer ya se encuentra ocupado");
        }
        if (unEnfermero != null && !unEnfermero.estaDisponible()) {
            throw new RecursosFaltantesException("El enfermero ya se encuentra ocupado");
        }

        unMedico.ocupar();
        unVehiculo.ocupar();
        unChofer.ocupar();

        this.medico = unMedico;
        this.vehiculo = unVehiculo;
        this.chofer = unChofer;
        
        // solo si el enfermero no es nulo lo ocupamos y lo sumamos a la lista
        if (unEnfermero != null) {
            unEnfermero.ocupar();
            this.enfermeros.add(unEnfermero);
        }
        
    }

    public void finalizarAsistencia(LocalDateTime fechaFin, String tipoAtencion, String diagnostico){
        if(this.fechaHoraFin != null){
            throw new IllegalStateException("La asistencia ya se encuentra finalizada.");
        }
        if(fechaFin == null || fechaFin.isBefore(fechaHoraInicio)){
            throw new FechasInvalidasException("La fecha fin no puese ser nula ni anterior a la fecha inicio");
        }
        if(tipoAtencion == null || tipoAtencion.isBlank() || diagnostico == null || diagnostico.isBlank()){
            throw new DatoObligatorioFaltanteException("el tipo de atencion y el diagnostico sob obligatorios");
        }
        this.fechaHoraFin = fechaFin;
        this.tipoAtencion = tipoAtencion;
        this.diagnostico = diagnostico;

        // Actualizamos el estado de la solicitud asociada si existe
        if (this.solicitud != null) {
            this.solicitud.setEstado(EstadoSolicitud.RESUELTA);
        }

        this.medico.liberar();
        this.chofer.liberar();
        this.vehiculo.liberar();

        for(int i = 0; i < this.enfermeros.size(); i++){
            this.enfermeros.get(i).liberar();
        }

        this.registros.add(new RegistroAsistencia(fechaFin, "finalizada", "Atencion:" + tipoAtencion + " Diagnostico:" + diagnostico));
        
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
    public String getTipoAtencion(){
        return tipoAtencion;
    }
    public String getDiagnostico() {
        return diagnostico;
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

    public Solicitud getSolicitud(){
        return this.solicitud;
    }

    /*SETTERS*/
    public void setSolicitud(Solicitud solicitud){
        this.solicitud = solicitud;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio){
        this.fechaHoraInicio = fechaHoraInicio; 
    }
    public void setFechaHoraFin(LocalDateTime fechaHoraFin){ 
        this.fechaHoraFin = fechaHoraFin; 
    }
    public void setTipoAtencion(String tipoAtencion) {
        this.tipoAtencion = tipoAtencion;
    }
    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }
    public void setVehiculo(Vehiculo vehiculo){ 
        if(vehiculo == null){ throw new RecursosFaltantesException(""); }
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