package emergenciamedica.repositorios;

import java.util.ArrayList;
import java.util.List;

import emergenciamedica.facturacion.Pago;

public class PagoRepositoryEnMemoria implements PagoRepository{

    private final ArrayList<Pago> pagos = new ArrayList<>();

    @Override
    public void registrarPago(Pago pago){

        if(pago == null){

            throw new IllegalArgumentException("El pago es obligatorio");

        } 
        else{

            pagos.add(pago);

        }

    }

    @Override
    public List<Pago> listar(){

        return new ArrayList<>(pagos);

    }
    
}