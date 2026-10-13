package emergenciamedica.repositorios;

import java.util.ArrayList;
import java.util.List;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Empleado;
import emergenciamedica.personal.Enfermero;
import emergenciamedica.personal.Medico;


public class PersonalRepositoryEnMemoria implements PersonalRepository{

    private List<Empleado> empleados;

    public PersonalRepositoryEnMemoria(){
        this.empleados = new ArrayList<>();
    }

    @Override
    public void guardarPersonal(Empleado empleado){
        if(empleado == null){
            throw new DatoObligatorioFaltanteException("");
        }
        if(existePersonal(empleado.getLegajo())){
            throw new IllegalArgumentException("ya existe un empleado con el legajo: " + empleado.getLegajo());
        }
        this.empleados.add(empleado);
    }


    @Override 
    public Empleado buscarPersonalPorLegajo(String legajo){
      if(legajo == null || legajo.isBlank()){
        throw new DatoObligatorioFaltanteException("");
      }  

      for(Empleado e : this.empleados){
        if(legajo.equals(e.getLegajo())){
            return e;
        }
      }
      return null;
    }

    @Override 
    public boolean existePersonal(String legajo){
        if(buscarPersonalPorLegajo(legajo) != null){
            return true;
        }
        return false;
    }



    @Override 
    public List<Medico> medicosDisponibles(){
        List<Medico> mDisponibles = new ArrayList<>();
        for(Empleado m : this.empleados){
            if(m.estaDisponible() && m instanceof Medico){ // pregunta si esta disponible y ademas si es de tipo Medico
                mDisponibles.add((Medico) m); // casteo
            }
        }
        return  mDisponibles;
    }

    @Override 
    public List<Chofer> choferesDisponibles(){
        List<Chofer> cDisponibles = new ArrayList<>();
        for(Empleado c : this.empleados){
            if(c.estaDisponible() && c instanceof Chofer){ // pregunta si esta disponible y ademas si es de tipo Medico
                cDisponibles.add((Chofer) c); // casteo
            }
        }
        return  cDisponibles;
    }

    @Override 
    public List<Enfermero> enfermerosDisponible(){
        List<Enfermero> eDisponibles = new ArrayList<>();
        for(Empleado e : this.empleados){
            if(e.estaDisponible() && e instanceof Enfermero){ // pregunta si esta disponible y ademas si es de tipo Medico
                eDisponibles.add((Enfermero) e); // casteo
            }
        }
        return  eDisponibles;
    }

    
}
