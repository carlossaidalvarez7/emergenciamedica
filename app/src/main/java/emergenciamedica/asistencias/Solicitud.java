package emergenciamedica.asistencias;

import java.time.LocalDateTime;

import emergenciamedica.Exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.afiliados.AfiliadoTitular;

public class Solicitud{

    private LocalDateTime fechaHora;
    private String motivo;
    private String ubicacion;
    private String prioridad;
    private EstadoSolicitud estado;
    private Asistencia asistencia;
    private AfiliadoTitular afiliado;

    public Solicitud(LocalDateTime fechaHora , String motivo , String ubicacion , String prioridad ,
        EstadoSolicitud estado , AfiliadoTitular afiliado){

        if(ubicacion == null || ubicacion.isBlank()){
            throw new DatoObligatorioFaltanteException("La solicitud requiere obligatoriamente de una ubicacion");
        }

        if(motivo == null || motivo.isBlank()){
            throw new DatoObligatorioFaltanteException("La solicitud requier obligatoriamente de un motovi");
        }

        if(afiliado == null){
            throw new DatoObligatorioFaltanteException("La solicitud requiere obligatoriamente de un afiliado");
        }
  
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.ubicacion = ubicacion;
        this.prioridad = prioridad;
        this.estado = estado;
        this.afiliado = afiliado;
        this.asistencia = null;
    
    }

    // METODO EQUALS
    @Override 
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if(obj.getClass() == null || this.getClass() != obj.getClass()){
            return false;
        }
        Solicitud solicitudEquals = (Solicitud) obj; //este es el objeto con el que tengo comparar
        return this.getAfiliado().equals(solicitudEquals.getAfiliado()) && this.fechaHora.equals(solicitudEquals.fechaHora);
    }

    /*GETTERS*/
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