package emergenciamedica.recursos;

import emergenciamedica.Exceptions.RecursosFaltantesException;

public class Vehiculo{

    private String patente;
    private String marca;
    private String modelo;
    private int anio;
    private EstadoVehiculo estado;

    public Vehiculo(String patente , String marca , String modelo ,int anio , EstadoVehiculo estado ){
        
        if(patente.isBlank()){
            throw new IllegalArgumentException("La patente del vehículo es obligatoria");
        }
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.estado = estado;

    }
    public void ocupar() {
    
        if(this.estado == EstadoVehiculo.EN_VIAJE || this.estado == EstadoVehiculo.EN_TALLER){
            throw new RecursosFaltantesException("El vehículo no está disponible para la asistencia (en viaje o en taller)");
        }
    
    this.estado = EstadoVehiculo.EN_VIAJE; 
    }
    
    public void liberarVehiculo(){
        this.setEstado(EstadoVehiculo.DISPONIBLE);
    }

    // METODO EQUALS
    @Override 
    public boolean equals(Object obj){ 
        if( this == obj){ // con esto se compara si entan en la misma direccion de memoria
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()){ //verificamos que el objeto no sea nulo o que no estemos comparando con otra clase
            return false;
        }
        Vehiculo vehiculo  = (Vehiculo) obj; //Casteo
        return this.getPatente().equals(vehiculo.getPatente());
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
        return anio;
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
        this.anio = año; 
    }

    public void setEstado(EstadoVehiculo estado){ 
        this.estado = estado; 
    }

}