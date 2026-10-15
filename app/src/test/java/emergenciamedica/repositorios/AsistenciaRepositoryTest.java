package emergenciamedica.repositorios;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.Test;
import emergenciamedica.asistencias.Asistencia;
import emergenciamedica.exceptions.FechasInvalidasException;;
public class AsistenciaRepositoryTest {
    
    @Test 
    public void testRegistrarYObtenrTodasLasAsistencias(){
        AsistenciaRepository repo1 = new AsistenciaRepositoryEnMemoria();
        Asistencia asistencia1 = new Asistencia(LocalDateTime.now(), "Nose que poner");
        Asistencia asistencia2 = new Asistencia(LocalDateTime.now(), "Nose que poner");

        repo1.registrarAsistencia(asistencia1);
        repo1.registrarAsistencia(asistencia2);

        List<Asistencia> resultado = repo1.obtenerTodas();

        assertEquals(2, resultado.size());
    }

    @Test 
    public void testBuscarPorFechasYFiltrarSoloLasQueEstenEnRangoValido() {
        AsistenciaRepository repo = new AsistenciaRepositoryEnMemoria();
        LocalDateTime ahora = LocalDateTime.now();
    
        Asistencia a1 = new Asistencia(ahora.minusDays(5), "Auxilio pasado"); // Hace 5 días
        Asistencia a2 = new Asistencia(ahora, "Auxilio de hoy");             // Hoy
        Asistencia a3 = new Asistencia(ahora.plusDays(10), "Auxilio futuro");// En 10 días
        
        repo.registrarAsistencia(a1);
        repo.registrarAsistencia(a2);
        repo.registrarAsistencia(a3);

       
        List<Asistencia> resultado = repo.buscarPorFechas(ahora.minusDays(6), ahora.plusDays(1));
        // solo deben haber entrado a1 y a2 (2 asistencias)
        assertEquals(2, resultado.size());
    }

    @Test
    public void testBuscarPorFechas_SinResultados_RetornaListaVacia() {
        AsistenciaRepository repo = new AsistenciaRepositoryEnMemoria();
        LocalDateTime ahora = LocalDateTime.now();

        repo.registrarAsistencia(new Asistencia(ahora, "Auxilio hoy"));

        // buscamos en un rango del mes pasado (hace 30 días hasta hace 20 días)
        List<Asistencia> resultado = repo.buscarPorFechas(ahora.minusDays(30), ahora.minusDays(20));

        // sebe devolver lista vacía, no null ni error
        assertTrue(resultado.isEmpty());
    }

    @Test(expected = FechasInvalidasException.class)
    public void testBuscarPorFechas_FechasInvertidas_LanzaExcepcion() {
        AsistenciaRepository repo = new AsistenciaRepositoryEnMemoria();
        LocalDateTime ahora = LocalDateTime.now();

        // inicio: mañana / fin: ayer
        repo.buscarPorFechas(ahora.plusDays(1), ahora.minusDays(1));
    }



}

