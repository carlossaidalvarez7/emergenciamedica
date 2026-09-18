package emergenciamedica.facturacion;

import java.time.LocalDateTime;

public class Pago{

    private LocalDateTime fechaPago;
    private Double monto;

    public Pago(LocalDateTime fechaPago , Double monto){

        this.fechaPago = fechaPago;
        this.monto = monto;

    }
    
}
