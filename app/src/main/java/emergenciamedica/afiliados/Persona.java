package emergenciamedica.afiliados;
import emergenciamedica.Exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.Exceptions.DatoObligatorioFaltanteException;


public abstract class Persona{

    private String apellido;
    private String nombre;
    private String dni;

    public Persona(String apellido , String nombre , String dni){

        if(dni.length() != 8){
            throw new DatoObligatorioFaltanteException("La longitud del DNI es inválida. Se esperaban exactamente 8 caracteres.");
        }

        if(apellido.isEmpty()){
            throw new IllegalArgumentException("El argumento 'apellido' es obligatorio y no puede estar vacío");
        }

        if(nombre.isEmpty()){
            throw new IllegalArgumentException ("El argumento 'nombre' es obligatorio y no puede estar vacío");
        }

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