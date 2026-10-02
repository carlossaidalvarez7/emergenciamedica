package emergenciamedica.recursos;

public class Vehiculo{

    private String patente;
    private String marca;
    private String modelo;
    private int año;
    private EstadoVehiculo estado;

    public Vehiculo(String patente , String marca , String modelo ,int año , EstadoVehiculo estado ){

        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.estado = estado;

    }

    /*GETTERS*/
    public String getPatente(){ 
        
        return patente; 
    
    }
    public String getMarca(){ 
        
        return marca;
    
    }
    public String getModelo(){ 
        
        return modelo;
    
    }
    public int getAño(){ 
        
        return año;
    
    }
    public EstadoVehiculo getEstado(){ 
        
        return estado; 
    
    }

    /*SETTERS*/
    public void setPatente(String patente){ 
        
        this.patente = patente; 
    
    }
    public void setMarca(String marca){ 
        
        this.marca = marca; 
    
    }
    public void setModelo(String modelo){ 
        
        this.modelo = modelo; 
    
    }
    public void setaño(int año){ 
        
        this.año = año; 
    
    }
    public void setEstado(EstadoVehiculo estado){ 
        
        this.estado = estado; 
    
    }

}