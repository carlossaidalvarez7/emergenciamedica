package emergenciamedica.modeloDeAsistencia;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Historial {

    private LocalDateTime fechaHora;
    private String accion;
    private String descripcion;


    public Historial(LocalDateTime fechaHora, String accion, String descripcion) {
        this.fechaHora = fechaHora;
        this.accion = accion;
        this.descripcion = descripcion;
    }
}