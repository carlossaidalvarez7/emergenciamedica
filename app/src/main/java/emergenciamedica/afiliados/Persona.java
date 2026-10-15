package emergenciamedica.afiliados;
import emergenciamedica.exceptions.DatoObligatorioFaltanteException;

public abstract class Persona{

    private String apellido;
    private String nombre;
    private String dni;

    public Persona(String apellido , String nombre , String dni){

        if(dni == null || dni.length() != 8 ){

            throw new DatoObligatorioFaltanteException("La longitud del DNI es invalida. Se esperaban exactamente 8 caracteres");
        
        }
        if(apellido == null || apellido.isBlank()){
            
            throw new DatoObligatorioFaltanteException("El argumento 'apellido' es obligatorio y no puede estar vacio");
        
        }
        if( nombre == null || nombre.isBlank()){
        
            throw new DatoObligatorioFaltanteException ("El argumento 'nombre' es obligatorio y no puede estar vacio");
        
        }

        this.apellido = apellido;
        this.nombre = nombre;
        this.dni = dni;

    }

    @Override 
    public boolean equals(Object obj){

        if(this == obj){

            return true;

        }

        if(obj == null || this.getClass() != obj.getClass()){

            return false;

        }

        Persona personaEquals = (Persona) obj;
        return this.getDni().equals(personaEquals.getDni());

    }

    @Override 
    public int hashCode(){
        return dni.hashCode();
    }

    public String getApellido(){
        return this.apellido;
    }

    public String getNombre(){
        return this.nombre;
    }

    public String getDni(){
        return this.dni;
    }

    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setDni(String dni){
        this.dni = dni;
    }

}