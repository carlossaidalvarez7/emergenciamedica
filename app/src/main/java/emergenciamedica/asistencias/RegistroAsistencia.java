package emergenciamedica.asistencias;

import java.time.LocalDateTime;

public class RegistroAsistencia{

    private LocalDateTime fechaHora;
    private String accion;
    private String descripcion;


    public RegistroAsistencia(LocalDateTime fechaHora, String accion, String descripcion){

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