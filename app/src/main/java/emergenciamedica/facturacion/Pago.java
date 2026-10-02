package emergenciamedica.facturacion;

import java.time.LocalDateTime;

public class Pago{

    private LocalDateTime fechaPago;
    private Double monto;
    private Factura factura; // atributo del tipo factura para la relacion de asociacion con Factura

    public Pago(LocalDateTime fechaPago , Double monto, Factura factura){

        this.fechaPago = fechaPago;
        this.monto = monto;
        this.factura = factura;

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