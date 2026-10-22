package emergenciamedica.asistencias;

import static org.junit.Assert.*;
import java.time.LocalDateTime;

import org.junit.Test;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.FechasInvalidasException;
import emergenciamedica.exceptions.RecursosFaltantesException;
import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Enfermero;
import emergenciamedica.personal.EstadoEmpleado;
import emergenciamedica.personal.Medico;
import emergenciamedica.recursos.EstadoVehiculo;
import emergenciamedica.recursos.Vehiculo;


public class AsistenciaTest {

    @Test 
    public void asignarRecursosDisponiblesPermiteConformarAsistencia(){
        Vehiculo ambulancia = new Vehiculo("AD1245", "toyota", "Hilux", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer1 = new Chofer("Sosa", "Ruben","12345678", "12", EstadoEmpleado.DISPONIBLE, "N1");
        Medico medico1 = new Medico("Lopez", "Eduardo", "12345678", "12", EstadoEmpleado.DISPONIBLE, "0130", "Pedriatra");
        Enfermero enfermero1 = new Enfermero("Sacaba", "Estaban ", "12345678", "14", EstadoEmpleado.DISPONIBLE, "208");

        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Nose que poner");

        asistencia.asignarRecursos(medico1, ambulancia, enfermero1, chofer1);

        
        assertFalse(ambulancia.estaDisponible());
        assertFalse(chofer1.estaDisponible());
        assertFalse(medico1.estaDisponible());
        assertFalse(enfermero1.estaDisponible());
    }

    @Test (expected = RecursosFaltantesException.class)
    public void testNoSePuedeUtilizarUnVehiculoEnEstadoTaller(){
        Vehiculo ambulancia = new Vehiculo("AD1245", "toyota", "Hilux", 2026, EstadoVehiculo.EN_TALLER);

        ambulancia.ocupar();
    }
     

    @Test 
    public void finalizarAsistenciaLiberaLosRecursosAsignados() {
        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer = new Chofer("Sosa", "Ruben", "12345678", "LEG-12", EstadoEmpleado.DISPONIBLE, "N1");
        Medico medico = new Medico("Lopez", "Eduardo", "12345678", "LEG-13", EstadoEmpleado.DISPONIBLE, "MED-01", "Pediatría");
        Enfermero enfermero = new Enfermero("Gomez", "Ana", "87654321", "LEG-14", EstadoEmpleado.DISPONIBLE, "ENF-01");
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "caida de ciclista");
        
        asistencia.asignarRecursos(medico, vehiculo, enfermero, chofer);
        
        asistencia.finalizarAsistencia(LocalDateTime.now().plusHours(2), "traslado", "fractura leve");
        
        assertTrue(chofer.estaDisponible());
        assertTrue(medico.estaDisponible());
        assertTrue(enfermero.estaDisponible());
        assertTrue(vehiculo.estaDisponible());
    }


    @Test (expected = RecursosFaltantesException.class )
    public void recursoOcupadoNoPuedeAsignarseAOtraAsistencia(){
        Asistencia asistencia1 = new Asistencia(LocalDateTime.now(), "caida de moto");
        Asistencia asistencia2 = new Asistencia(LocalDateTime.now(), "caida de ciclista");

        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer = new Chofer("Sosa", "Ruben", "12345678", "LEG-12", EstadoEmpleado.DISPONIBLE, "N1");
        Medico medico = new Medico("Lopez", "Eduardo", "12345678", "LEG-13", EstadoEmpleado.DISPONIBLE, "MED-01", "Pediatría");
        Enfermero enfermero = new Enfermero("Gomez", "Ana", "87654321", "LEG-14", EstadoEmpleado.DISPONIBLE, "ENF-01");

        asistencia1.asignarRecursos(medico, vehiculo, enfermero, chofer);
        asistencia2.asignarRecursos(medico, vehiculo, enfermero, chofer);
    
    }

    @Test (expected = DatoObligatorioFaltanteException.class)
    public void noPermiteFinalizarAsistenciaSinResultadoCompleto(){
        Asistencia asistencia3 = new Asistencia(LocalDateTime.now(), "caida de moto");
    
        asistencia3.finalizarAsistencia(LocalDateTime.now().plusHours(3), "traslado", null);
    }

    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteConformarAsistenciaSinRecursosObligatorios () {
        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer = new Chofer("Sosa", "Ruben", "12345678", "LEG-12", EstadoEmpleado.DISPONIBLE, "N1");
        Enfermero enfermero = new Enfermero("Gomez", "Ana", "87654321", "LEG-14", EstadoEmpleado.DISPONIBLE, "ENF-01");
        
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        // va a fallar porque medico es null
        asistencia.asignarRecursos(null, vehiculo, enfermero, chofer);
    }

    @Test(expected = FechasInvalidasException.class)
    public void testNoSePuedeFinalizarConFechaAnteriorAlInicio() {
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Caída de ciclista");
        
        // fecha fin de asitencia anterior a la de inicio
        asistencia.finalizarAsistencia(LocalDateTime.now().minusDays(1), "Urgencia", "Fuera de peligro");
    }

    @Test
    public void testAsistenciaGetters() {
        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer = new Chofer("Sosa", "Ruben", "12345678", "LEG-12", EstadoEmpleado.DISPONIBLE, "N1");
        Medico medico = new Medico("Lopez", "Eduardo", "12345678", "LEG-13", EstadoEmpleado.DISPONIBLE, "MED-01", "Pediatría");
        Enfermero enfermero = new Enfermero("Gomez", "Ana", "87654321", "LEG-14", EstadoEmpleado.DISPONIBLE, "ENF-01");
        
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Control de rutina");
        asistencia.asignarRecursos(medico, vehiculo, enfermero, chofer);

        assertEquals(medico, asistencia.getMedico());
        assertEquals(vehiculo, asistencia.getVehiculo());
        assertEquals(chofer, asistencia.getChofer());
        assertFalse(asistencia.getEnfermeros().isEmpty());
        assertNotNull(asistencia.getRegistros());
    }


    @Test 
    public void crearAsistenciaRegistraInformacionObligatoria(){
        LocalDateTime ahora = LocalDateTime.now();
        Asistencia asistencia = new Asistencia(ahora, "Control de rutina");
        
        assertEquals(ahora, asistencia.getFechaHoraInicio());
        assertNotNull(asistencia.getRegistros());
        assertFalse(asistencia.getRegistros().isEmpty());
    }

    @Test(expected = IllegalStateException.class)
    public void noPermiteTransicionesDeEstadoInvalidas() {
        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer = new Chofer("Sosa", "Ruben", "12345678", "LEG-12", EstadoEmpleado.DISPONIBLE, "N1");
        Medico medico = new Medico("Lopez", "Eduardo", "12345678", "LEG-13", EstadoEmpleado.DISPONIBLE, "MED-01", "Pediatría");
        Enfermero enfermero = new Enfermero("Gomez", "Ana", "87654321", "LEG-14", EstadoEmpleado.DISPONIBLE, "ENF-01");
        
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio por caída");
        asistencia.asignarRecursos(medico, vehiculo, enfermero, chofer);
        
        
        asistencia.finalizarAsistencia(LocalDateTime.now().plusHours(1), "Traslado", "Fractura de muñeca");
        
        // transicin invalida: no se puede volver a finalizar una asistencia ya cerrada
        asistencia.finalizarAsistencia(LocalDateTime.now().plusHours(2), "Traslado", "Reactivación inválida");
    }
    
}
