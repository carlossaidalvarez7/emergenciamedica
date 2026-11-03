package emergenciamedica.integracion.CicloDeVida;

import static org.junit.Assert.assertEquals;

import java.time.LocalDateTime;

import org.junit.Test;

import emergenciamedica.asistencias.Asistencia;
import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Enfermero;
import emergenciamedica.personal.EstadoEmpleado;
import emergenciamedica.personal.Medico;
import emergenciamedica.recursos.EstadoVehiculo;
import emergenciamedica.recursos.Vehiculo;
import emergenciamedica.repositorios.AsistenciaRepository;
import emergenciamedica.repositorios.AsistenciaRepositoryEnMemoria;
import emergenciamedica.repositorios.PersonalRepository;
import emergenciamedica.repositorios.PersonalRepositoryEnMemoria;
import emergenciamedica.repositorios.VehiculoRepository;
import emergenciamedica.repositorios.VehiculoRepositoryEnMemoria;

public class CicloDeVidaAsistenciaTest {
    
   @Test 
   public void testFlujoCompletoDeAsignacionYFinalizacion(){

    // Instanciamos los repositorios 
    VehiculoRepository vehiculoRepo = new VehiculoRepositoryEnMemoria();
    PersonalRepository personalRepo = new PersonalRepositoryEnMemoria();
    AsistenciaRepository asistenciaRepo = new AsistenciaRepositoryEnMemoria();

    // Instanciamos al personal y recursos
    Vehiculo ambulancia = new Vehiculo("AC123CD", "Ford", "Transit", 2023, EstadoVehiculo.DISPONIBLE);
    vehiculoRepo.guardarVehiculo(ambulancia);

    Medico medico  = new Medico("Silvera", "German", "12345678", "MED-001", EstadoEmpleado.DISPONIBLE, "01234", "Cardiología");
    Chofer chofer = new Chofer("Gómez", "Luis", "40111222", "CHO-001", EstadoEmpleado.DISPONIBLE, "D1-Profesional");
    Enfermero enfermero = new Enfermero("Gomez", "Ana", "87654321", "LEG-14", EstadoEmpleado.DISPONIBLE, "ENF-01");

    personalRepo.guardarPersonal(medico);
    personalRepo.guardarPersonal(chofer);
    personalRepo.guardarPersonal(enfermero);

    // Creamos una asistencia 
    Asistencia asistenciaPrueba = new Asistencia(LocalDateTime.now(), "Paciente reporta fuerte dolor de pecho y dificultad para respirار");
    asistenciaRepo.registrarAsistencia(asistenciaPrueba);

    // Asignamos recursos incluyendo al enfermero (obligatorio por B2)
    asistenciaPrueba.asignarRecursos(medico, ambulancia, enfermero, chofer);

    // Comprobamos que los estados del personal y del vehículo cambien 
    assertEquals(EstadoVehiculo.EN_VIAJE, ambulancia.getEstado());
    assertEquals(EstadoEmpleado.EN_ASISTENCIA, medico.getEstado());
    assertEquals(EstadoEmpleado.EN_ASISTENCIA, chofer.getEstado());
    assertEquals(EstadoEmpleado.EN_ASISTENCIA, enfermero.getEstado());


    // Finalizamos la asistencia 
    asistenciaPrueba.finalizarAsistencia(LocalDateTime.now().plusHours(1), "Atención en domicilio", "Estabilizado, sin traslado");

    // Comprobamos que todos volvieron a estar disponibles
    assertEquals(EstadoVehiculo.DISPONIBLE, ambulancia.getEstado());
    assertEquals(EstadoEmpleado.DISPONIBLE, medico.getEstado());
    assertEquals(EstadoEmpleado.DISPONIBLE, chofer.getEstado());
    assertEquals(EstadoEmpleado.DISPONIBLE, enfermero.getEstado());
    }

}