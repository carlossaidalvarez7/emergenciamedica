package emergenciamedica.facturacion;

import java.time.LocalDateTime;

public class Pago{

    private LocalDateTime fechaPago;
    private Double monto;

    public Pago(LocalDateTime fechaPago , Double monto){

        this.fechaPago = fechaPago;
        this.monto = monto;

    }
    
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

}