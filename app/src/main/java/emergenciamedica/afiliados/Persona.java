package emergenciamedica.afiliados;

public abstract class Persona{

    private String apellido;
    private String nombre;
    private String dni;

    public Persona(String apellido , String nombre , String dni){

        this.apellido = apellido;
        this.nombre = nombre;
        this.dni = dni;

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