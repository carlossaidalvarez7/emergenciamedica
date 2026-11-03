package emergenciamedica.repositorios;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import emergenciamedica.facturacion.EstadoFactura;
import emergenciamedica.facturacion.Factura;

public class FacturaRepositoryEnMemoria implements FacturaRepository{

    private final ArrayList<Factura> facturas = new ArrayList<>();

    @Override
    public void agregar(Factura factura){

        if(factura == null){

            throw new IllegalArgumentException("La factura es obligatoria");

        }
        if(buscarPorPeriodo(factura.getPeriodoMensual()).isPresent()){

            throw new IllegalArgumentException("Ya existe una factura registrada para ese período mensual");
        }else{

            facturas.add(factura);

        }

    }

    @Override
    public Optional<Factura> buscarPorPeriodo(YearMonth periodoMensual){
        
        for(Factura f : facturas){

            if(f.getPeriodoMensual().equals(periodoMensual)){

                return Optional.of(f);

            }

        }

        return Optional.empty();

    }

    @Override
    public List<Factura> listar(){

        return new ArrayList<>(facturas);

    }

    @Override
    public List<Factura> listarPendientes(){

        List<Factura> pendientes = new ArrayList<>();
        for(Factura f : facturas){

            if(f.getEstado() == EstadoFactura.PENDIENTE){

                pendientes.add(f);

            }

        }

        return pendientes;

    }

    @Override
    public List<Factura> listarPagadas(){

        List<Factura> pagadas = new ArrayList<>();
        for(Factura f : facturas){

            if(f.getEstado() == EstadoFactura.PAGADA){

                pagadas.add(f);

            }

        }

        return pagadas;

    }
    
}