package emergenciamedica.recursos;

public interface RecursoAsignable {
    boolean estaDisponible();
    void ocupar();
    void liberar();
}