package emergenciamedica.repositorios;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

import emergenciamedica.facturacion.Factura;

public interface FacturaRepository{

    void agregar(Factura factura);

    Optional<Factura> buscarPorPeriodo(YearMonth periodoMensual);

    List<Factura> listar();

    List<Factura> listarPendientes();

    List<Factura> listarPagadas();
    
}