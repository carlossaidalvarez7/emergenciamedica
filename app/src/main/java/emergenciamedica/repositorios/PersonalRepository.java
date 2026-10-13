package emergenciamedica.repositorios;

import java.util.List;

import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Empleado;
import emergenciamedica.personal.Enfermero;
import emergenciamedica.personal.Medico;

public interface PersonalRepository {

    void guardarPersonal(Empleado empleado);
    Empleado buscarPersonalPorLegajo(String Legajo);
    boolean existePersonal(String legajo);
    List<Medico> medicosDisponibles();
    List<Chofer> choferesDisponibles();
    List<Enfermero> enfermerosDisponible();
    
}
