package emergenciamedica.facturacion;

import java.time.LocalDateTime;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.ImporteInvalidoException;

public class Pago{

    private LocalDateTime fechaPago;
    private Double monto;
    private Factura factura; // atributo del tipo factura para la relacion de asociacion con Factura

    public Pago(LocalDateTime fechaPago , Double monto, Factura factura){

    if (monto == null || factura == null || fechaPago == null) {
        throw new DatoObligatorioFaltanteException("Error: Fecha, monto y factura son obligatorios para el pago.");
    }

    if (monto < 0){
        throw new ImporteInvalidoException("El monto del pago debe ser mayor a cero");
    }

        this.fechaPago = fechaPago;
        this.monto = monto;
        this.factura = factura;

        // Al registrar el pago por el total, la factura pasa a estar cancelada
        this.factura.marcarComoPagada();

    }
    
    public LocalDateTime getFechaPago(){
        return fechaPago;
    }

    public Double getMonto(){
        return monto;
    }

    public Factura getFactura(){         
        return factura;    
    }

    public void setFechaPago(LocalDateTime fechaPago){
        this.fechaPago = fechaPago;
    }

    public void setMonto(Double monto){
        this.monto = monto;
    }

    public void setFactura(Factura factura){        
        this.factura = factura; 
    }
}