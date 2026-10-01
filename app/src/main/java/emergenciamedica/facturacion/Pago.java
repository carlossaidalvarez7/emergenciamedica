package emergenciamedica.facturacion;

import java.time.LocalDateTime;

public class Pago{

    private LocalDateTime fechaPago;
    private Double monto;

    private Factura factura; // atrivuto del tipo facturua para la relacion de asociacion con Factura

    public Pago(LocalDateTime fechaPago , Double monto, Factura factura){

        this.fechaPago = fechaPago;
        this.monto = monto;
        this.factura = factura;

    }
    /* 
    public LocalDateTime getFechaPago(){
        return this.fechaPago;
    }

    public Double getMonto(){
        return this.monto;
    }

    public void setFechaPago(LocalDateTime fechaPago){
        this.fechaPago = fechaPago;
    }

    public void setMonto(Double monto){
        this.monto = monto;
    }
    */
}