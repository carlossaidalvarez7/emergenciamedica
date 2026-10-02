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