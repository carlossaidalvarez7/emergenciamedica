package emergenciamedica.asistencias;

import java.time.LocalDateTime;
import java.util.Objects;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;

public class RegistroAsistencia{

    private LocalDateTime fechaHora;
    private String accion;
    private String descripcion;

    public RegistroAsistencia(LocalDateTime fechaHora, String accion, String descripcion){

        if(fechaHora == null){
            throw new DatoObligatorioFaltanteException("El registro de la asistencia requiere una fecha y hora obligatoriamente");
        }
        if(descripcion == null || descripcion.isBlank()){
            throw new DatoObligatorioFaltanteException("El registro debe contener una descripción válida de lo sucedido");
        }
        this.fechaHora = fechaHora;
        this.accion = accion;
        this.descripcion = descripcion;
    
    }

    //METODO EQUALS
    @Override 
    public boolean equals(Object obj){
        if ( this == obj){
            return true;
        }
        if ( obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        RegistroAsistencia registroEquals = (RegistroAsistencia) obj;
        return this.getFechaHora().equals(registroEquals.getFechaHora());
    }

    @Override
    public int hashCode(){

        return Objects.hash(fechaHora);

    }

    public LocalDateTime getFechaHora(){ 
        return fechaHora; 
    }

    public String getAccion(){ 
        return accion;
    }

    public String getDescripcion(){   
        return descripcion; 
    }

    public void setFechaHora(LocalDateTime fechaHora){ 
        this.fechaHora = fechaHora; 
    }

    public void setAccion(String accion){  
        this.accion = accion;
    }

    public void setDescripcion(String descripcion){ 
        this.descripcion = descripcion; 
    }

}