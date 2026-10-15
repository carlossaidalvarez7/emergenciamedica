package emergenciamedica.asistencias;

import java.time.LocalDateTime;
import java.util.Objects;

import emergenciamedica.afiliados.AfiliadoTitular;
import emergenciamedica.afiliados.Persona;
import emergenciamedica.exceptions.DatoObligatorioFaltanteException;

public class Solicitud{

    private LocalDateTime fechaHora;
    private String motivo;
    private String ubicacion;
    private String prioridad;
    private EstadoSolicitud estado;
    private Asistencia asistencia;
    private AfiliadoTitular afiliado;
    private Persona paciente; // perosona que solicita o recibe la atencion
    
    public Solicitud(LocalDateTime fechaHora , String motivo , String ubicacion , AfiliadoTitular afiliado,
        Persona paciente){

        if(ubicacion == null || ubicacion.isBlank()){
            throw new DatoObligatorioFaltanteException("La solicitud requiere obligatoriamente de una ubicacion");
        }
        
        if (motivo == null || motivo.isBlank()) {
            throw new DatoObligatorioFaltanteException("El motivo es obligatorio.");
        }

        if (afiliado == null || paciente == null) {
            throw new DatoObligatorioFaltanteException("El afiliado y el paciente son obligatorios.");
        }
        
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.ubicacion = ubicacion;
        this.afiliado = afiliado;
        this.paciente = paciente;
        this.estado = EstadoSolicitud.PENDIENTE;
    
    }

    public boolean esValidaParaAtencion(){

        // 1. El titular no debe tener mora mayor a 2 meses
        if(!this.afiliado.puedeSolicitarAsistencia()){

            return false;

        }
        // 2. El paciente debe ser el titular o pertenecer a su grupo familiar
        if(!this.afiliado.perteneceAlGrupo(this.paciente)){

            return false;

        }

        return true;
        
    }

    // METODO EQUALS
    @Override 
    public boolean equals(Object obj){

        if(this == obj){
        
            return true;
        
        }

        if(obj == null || this.getClass() != obj.getClass()){

            return false;

        }
        
        Solicitud solicitudEquals = (Solicitud) obj;
        
        if(this.fechaHora == null || solicitudEquals.getFechaHora() == null || this.afiliado == null){

            return false;

        }

        return this.getAfiliado().equals(solicitudEquals.getAfiliado()) 
            && this.fechaHora.equals(solicitudEquals.getFechaHora());

    }

    @Override
    public int hashCode(){

        return Objects.hash(afiliado, fechaHora);
    
    }

    /*GETTERS*/
    public Persona getPaciente(){
        return paciente;
    }

    public LocalDateTime getFechaHora(){ 
        return fechaHora; 
    }

    public String getMotivo(){
        return motivo; 
    }

    public String getUbicacion(){ 
        return ubicacion; 
    }

    public String getPrioridad(){     
        return prioridad; 
    }

    public EstadoSolicitud getEstado(){ 
        return estado; 
    }

    public Asistencia getAsistencia(){     
        return asistencia; 
    }

    public AfiliadoTitular getAfiliado(){     
        return afiliado; 
    }

    /*SETTERS*/
    public void setFechaHora(LocalDateTime fechaHora){ 
        this.fechaHora = fechaHora; 
    }

    public void setMotivo(String motivo){ 
        this.motivo = motivo; 
    }

    public void setUbicacion(String ubicacion){ 
        this.ubicacion = ubicacion; 
    }

    public void setPrioridad(String prioridad){ 
        this.prioridad = prioridad; 
    }

    public void setEstado(EstadoSolicitud estado){ 
        this.estado = estado; 
    }

    public void setAsistencia(Asistencia asistencia){     
        this.asistencia = asistencia; 
    }

    public void setAfiliado(AfiliadoTitular afiliado){     
        this.afiliado = afiliado; 
    }
}