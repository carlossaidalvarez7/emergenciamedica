package emergenciamedica.recursos;

import java.util.Objects;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.RecursosFaltantesException;

public class Vehiculo implements RecursoAsignable{

    private String patente;
    private String marca;
    private String modelo;
    private int anio;
    private EstadoVehiculo estado;

    public Vehiculo(String patente , String marca , String modelo ,int anio , EstadoVehiculo estado ){

        if(patente == null || patente.isBlank()){

            throw new DatoObligatorioFaltanteException("La patente del vehiculo es obligatoria");

        }
        if(estado == null){

            throw new DatoObligatorioFaltanteException("El estado del vehiculo es obligatorio");

        }

        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.estado = estado;

    }

    @Override 
    public boolean estaDisponible(){

        return this.estado == EstadoVehiculo.DISPONIBLE;

    }

    @Override 
    public void ocupar(){

        if(!estaDisponible()){

            throw new RecursosFaltantesException("El vehiculo no esta disponible (en viaje o en taller) ");

        }

        this.estado = EstadoVehiculo.EN_VIAJE;
        
    }

    @Override 
    public void liberar(){

        this.estado = EstadoVehiculo.DISPONIBLE;

    }

    // METODO EQUALS
    @Override 
    public boolean equals(Object obj){ 
        if(this == obj){ // con esto se compara si entan en la misma direccion de memoria

            return true;

        }
        if(obj == null || this.getClass() != obj.getClass()){ //verificamos que el objeto no sea nulo o que no estemos comparando con otra clase
            return false;

        }

        Vehiculo vehiculo  = (Vehiculo) obj; //Casteo
        return this.getPatente().equals(vehiculo.getPatente());

    }

    @Override
    public int hashCode(){

        return Objects.hash(patente);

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

    public int getAnio(){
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

    public void setAnio(int anio){ 
        this.anio = anio; 
    }

    public void setEstado(EstadoVehiculo estado){ 
        this.estado = estado; 
    }

}