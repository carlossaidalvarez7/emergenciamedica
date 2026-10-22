package emergenciamedica.repositorios;

import java.util.List;

import emergenciamedica.facturacion.Pago;

public interface PagoRepository{

    void registrarPago(Pago pago);

    List<Pago> listar();
    
}