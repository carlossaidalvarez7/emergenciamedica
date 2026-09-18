package emergenciamedica.facturacion;

import java.time.YearMonth;

public class Factura{

    private YearMonth periodoMensual;
    private Double importeTotal;
    private EstadoFactura estado;

    public Factura(YearMonth periodoMensual , Double importeTotal , EstadoFactura estado){

        this.periodoMensual = periodoMensual;
        this.importeTotal = importeTotal;
        this.estado = estado;

    }
    
}
