package emergenciamedica.integracion.FaltaDeRecursos;

import java.time.LocalDateTime;

import org.junit.Test;

import emergenciamedica.asistencias.Asistencia;
import emergenciamedica.exceptions.RecursosFaltantesException;
import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.EstadoEmpleado;
import emergenciamedica.personal.Medico;
import emergenciamedica.recursos.Vehiculo;
import emergenciamedica.repositorios.AsistenciaRepository;
import emergenciamedica.repositorios.AsistenciaRepositoryEnMemoria;
import emergenciamedica.repositorios.PersonalRepository;
import emergenciamedica.repositorios.PersonalRepositoryEnMemoria;
import emergenciamedica.repositorios.VehiculoRepository;
import emergenciamedica.repositorios.VehiculoRepositoryEnMemoria;

public class FaltaDeRecursosIntegracionTest {
    
    @Test (expected = RecursosFaltantesException.class)
    public void testFaltaDeRecursos(){

    VehiculoRepository vehiculoRepo = new VehiculoRepositoryEnMemoria();
    PersonalRepository personalRepo = new PersonalRepositoryEnMemoria();
    AsistenciaRepository asistenciaRepo = new AsistenciaRepositoryEnMemoria();
    
    

    Medico medico  = new Medico("Silvera", "German", "12345678", "MED-001", EstadoEmpleado.DISPONIBLE, "01234", "Cardiología");
    Chofer chofer = new Chofer("Gómez", "Luis", "40111222", "CHO-001", EstadoEmpleado.DISPONIBLE,"D1-Profesional");
    personalRepo.guardarPersonal(medico);
    personalRepo.guardarPersonal(chofer);

    Asistencia asistenciaPrueba = new Asistencia(LocalDateTime.now(), "Paciente reporta fuerte dolor de pecho y dificultad para respirar");
    asistenciaRepo.registrarAsistencia(asistenciaPrueba);

    Vehiculo ambulanciaDisponible = vehiculoRepo.buscarPorPatente("AB123CD");

    //Como devuelve null, la asignación hace saltar la excepción de recursos faltantes
    asistenciaPrueba.asignarRecursos(medico, ambulanciaDisponible, null, chofer);

    }

}
