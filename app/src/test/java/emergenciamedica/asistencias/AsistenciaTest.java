package emergenciamedica.asistencias;

import static org.junit.Assert.*;
import java.time.LocalDateTime;

import org.junit.Test;

import emergenciamedica.afiliados.AfiliadoTitular;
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

    //Los test de aca abajo cubren lo que seria testNoPermiteConformarAsistenciaSinRecursosObligatorios

    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteConformarAsistenciaSinMedico () {
        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer = new Chofer("Sosa", "Ruben", "12345678", "LEG-12", EstadoEmpleado.DISPONIBLE, "N1");
        Enfermero enfermero = new Enfermero("Gomez", "Ana", "87654321", "LEG-14", EstadoEmpleado.DISPONIBLE, "ENF-01");
        
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        // va a fallar porque medico es null
        asistencia.asignarRecursos(null, vehiculo, enfermero, chofer);
    }

    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteConformarAsistenciaSinVehiculo() {
        Medico m = new Medico("Lopez", "E", "11223344", "L-13", EstadoEmpleado.DISPONIBLE, "M-01", "Pediatría");
        Chofer c = new Chofer("Sosa", "R", "12345678", "L-12", EstadoEmpleado.DISPONIBLE, "N1");
        Enfermero e = new Enfermero("Gomez", "A", "87654321", "L-14", EstadoEmpleado.DISPONIBLE, "E-01");
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        
        asistencia.asignarRecursos(m, null, e, c); // Vehículo null
    }

    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteConformarAsistenciaSinChofer() {
        Vehiculo v = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Medico m = new Medico("Lopez", "E", "11223344", "L-13", EstadoEmpleado.DISPONIBLE, "M-01", "Pediatría");
        Enfermero e = new Enfermero("Gomez", "A", "87654321", "L-14", EstadoEmpleado.DISPONIBLE, "E-01");
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        
        asistencia.asignarRecursos(m, v, e, null); // Chofer null
    }

    //faltante del B2
    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteConformarAsistenciaSinEnfermero() {
        Vehiculo v = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Medico m = new Medico("Lopez", "E", "11223344", "L-13", EstadoEmpleado.DISPONIBLE, "M-01", "Pediatría");
        Chofer c = new Chofer("Perez", "C", "12345678", "L-15", EstadoEmpleado.DISPONIBLE, "C-01");
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        
        asistencia.asignarRecursos(m, v, null, c); // Enfermero null
    }

    ///////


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
        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        Solicitud solicitud = new Solicitud(ahora, "Control de rutina", "Calle 1", titular, titular);
        
        Asistencia asistencia = new Asistencia(ahora, "Control de rutina");
        asistencia.setSolicitud(solicitud);

        assertEquals(ahora, asistencia.getFechaHoraInicio());
        assertFalse(asistencia.getRegistros().isEmpty());
        assertNotNull(asistencia.getSolicitud());
        assertEquals(titular, asistencia.getSolicitud().getAfiliado());
        assertEquals(titular, asistencia.getSolicitud().getPaciente());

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

    
    @Test(expected = DatoObligatorioFaltanteException.class)
    public void noPermiteFinalizarAsistenciaSinTipoAtencion() {
        Asistencia asistencia3 = new Asistencia(LocalDateTime.now(), "caida de moto");
        asistencia3.finalizarAsistencia(LocalDateTime.now().plusHours(3), null, "Fractura leve");
    }

   
    @Test
    public void finalizarAsistenciaRegistraResultadoYActualizaEstado() {
        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Chofer chofer = new Chofer("Sosa", "Ruben", "12345678", "LEG-12", EstadoEmpleado.DISPONIBLE, "N1");
        Medico medico = new Medico("Lopez", "Eduardo", "12345678", "LEG-13", EstadoEmpleado.DISPONIBLE, "MED-01", "Pediatría");
        Enfermero enfermero = new Enfermero("Gomez", "Ana", "87654321", "LEG-14", EstadoEmpleado.DISPONIBLE, "ENF-01");
        
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "caida de ciclista");
        
        // Asociamos una solicitud para probar el estado final (C3)
        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        Solicitud solicitud = new Solicitud(LocalDateTime.now(), "caida", "Calle 1", titular, titular);
        asistencia.setSolicitud(solicitud);

        asistencia.asignarRecursos(medico, vehiculo, enfermero, chofer);
        
        asistencia.finalizarAsistencia(LocalDateTime.now().plusHours(2), "Atencion en domicilio", "Heridas leves");
        
        assertEquals("Atencion en domicilio", asistencia.getTipoAtencion());
        assertEquals("Heridas leves", asistencia.getDiagnostico());
        //verifica el estado final para el C3
        assertEquals(EstadoSolicitud.RESUELTA, asistencia.getSolicitud().getEstado());
    }

    //faltantes del B3
    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteAsignarVehiculoOcupadoIndependientemente() {
        Vehiculo v = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.EN_VIAJE); // Usando tu enum real
        Medico m = new Medico("Lopez", "E", "11223344", "L-13", EstadoEmpleado.DISPONIBLE, "M-01", "Pediatría");
        Chofer c = new Chofer("Perez", "C", "12345678", "L-15", EstadoEmpleado.DISPONIBLE, "C-01");
        Enfermero e = new Enfermero("Gomez", "A", "87654321", "L-14", EstadoEmpleado.DISPONIBLE, "E-01");
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        
        asistencia.asignarRecursos(m, v, e, c);
    }

    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteAsignarMedicoOcupadoIndependientemente() {
        Vehiculo v = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Medico m = new Medico("Lopez", "E", "11223344", "L-13", EstadoEmpleado.EN_ASISTENCIA, "M-01", "Pediatría");
        Chofer c = new Chofer("Perez", "C", "12345678", "L-15", EstadoEmpleado.DISPONIBLE, "C-01");
        Enfermero e = new Enfermero("Gomez", "A", "87654321", "L-14", EstadoEmpleado.DISPONIBLE, "E-01");
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        
        asistencia.asignarRecursos(m, v, e, c);
    }

    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteAsignarChoferOcupadoIndependientemente() {
        Vehiculo v = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Medico m = new Medico("Lopez", "E", "11223344", "L-13", EstadoEmpleado.DISPONIBLE, "M-01", "Pediatría");
        Chofer c = new Chofer("Perez", "C", "12345678", "L-15", EstadoEmpleado.EN_ASISTENCIA, "C-01");
        Enfermero e = new Enfermero("Gomez", "A", "87654321", "L-14", EstadoEmpleado.DISPONIBLE, "E-01");
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        
        asistencia.asignarRecursos(m, v, e, c);
    }

    @Test(expected = RecursosFaltantesException.class)
    public void noPermiteAsignarEnfermeroOcupadoIndependientemente() {
        Vehiculo v = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Medico m = new Medico("Lopez", "E", "11223344", "L-13", EstadoEmpleado.DISPONIBLE, "M-01", "Pediatría");
        Chofer c = new Chofer("Perez", "C", "12345678", "L-15", EstadoEmpleado.DISPONIBLE, "C-01");
        Enfermero e = new Enfermero("Gomez", "A", "87654321", "L-14", EstadoEmpleado.EN_ASISTENCIA, "E-01");
        Asistencia asistencia = new Asistencia(LocalDateTime.now(), "Auxilio");
        
        asistencia.asignarRecursos(m, v, e, c);
    }

}