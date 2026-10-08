package emergenciamedica.asistencias;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertEquals;

import java.time.LocalDateTime;

import org.junit.Test;

import emergenciamedica.Exceptions.FechasInvalidasException;
import emergenciamedica.Exceptions.RecursosFaltantesException;
import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Enfermero;
import emergenciamedica.personal.EstadoEmpleado;
import emergenciamedica.personal.Medico;
import emergenciamedica.recursos.EstadoVehiculo;
import emergenciamedica.recursos.Vehiculo;

public class AsistenciaTest {

    @Test
    public void testNoSePuedeUtilizarUnVehiculoEnEstadoTaller(){
        Vehiculo ambulancia = new Vehiculo("AD1245", "toyota", "Hilux", 2026, EstadoVehiculo.EN_TALLER);

        assertThrows(RecursosFaltantesException.class, () ->{
            ambulancia.ocupar();
        });
    }

    @Test 
    public void testNoSePuedeFinalizarUnaAsistenciaYaFinalizada(){
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Choque en la avenida", "Llamado al 911", "Se despacha unidad");
        asistencia.finalizarAsistencia(LocalDateTime.now().plusHours(2), "Paciente estabilizado y trasladado");

        assertThrows(RuntimeException.class, () -> {
            
            asistencia.finalizarAsistencia(LocalDateTime.now().plusHours(3), "Intentando finalizar otra vez");
            
        });
    }

    @Test 
    public void testNoSePuedeFinalizarConFechasAnteriorAlInicio(){

        Asistencia asistencia1  = new Asistencia(LocalDateTime.now(), "Caida de un ciclista", "Llamada al 911", "Se despecha unidad");

        assertThrows(FechasInvalidasException.class , () ->{
            asistencia1.finalizarAsistencia(LocalDateTime.now().minusDays(1), "Fuera de peligro");
        });
    }

    @Test 
    public void testNoSePuedeAsignarRecursosSinMedico(){
        Vehiculo vehiculo1 = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer1 = new Chofer("Sosa", "Ruben","12345678", "12", EstadoEmpleado.DISPONIBLE, "N1");
        Asistencia asistencia1  = new Asistencia(LocalDateTime.now(), "Caida de un ciclista", "Llamada al 911", "Se despecha unidad");

        assertThrows(RecursosFaltantesException.class, ()->{
            asistencia1.asignarRecursos(null, vehiculo1, null, chofer1);
        });
    }


    @Test 
    public void testFinalizarAsistenciaLiberaLosRecursos(){
        Vehiculo vehiculo1 = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer1 = new Chofer("Sosa", "Ruben","12345678", "12", EstadoEmpleado.DISPONIBLE, "N1");
        Medico medico1 = new Medico("Lopez", "Eduardo", "12345678", "12", EstadoEmpleado.DISPONIBLE, "0130", "Pedriatra");

        Asistencia asistencia1  = new Asistencia(LocalDateTime.now(), "Caida de un ciclista", "Llamada al 911", "Se despecha unidad");

        asistencia1.asignarRecursos(medico1, vehiculo1, null, chofer1);

        asistencia1.finalizarAsistencia(LocalDateTime.now().plusHours(2), "Excelente");

        assertEquals(EstadoVehiculo.DISPONIBLE, vehiculo1.getEstado());
        assertEquals(EstadoEmpleado.DISPONIBLE, chofer1.getEstado());
        assertEquals(EstadoEmpleado.DISPONIBLE, medico1.getEstado());
    }
}
