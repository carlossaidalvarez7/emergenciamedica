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

    public YearMonth getPeriodoMensual(){
        
        return this.periodoMensual;
    
    }
    public Double getImporteTotal(){
        
        return this.importeTotal;
    
    }
    public EstadoFactura getEstado(){
        
        return this.estado;
    
    }

    public void setPeriodoMensual(YearMonth periodoMensual){
        
        this.periodoMensual = periodoMensual;
    
    }
    public void setImporteTotal(Double importeTotal){
        
        this.importeTotal = importeTotal;
    
    }
    public void setEstado(EstadoFactura estado){
        
        this.estado = estado;
    
    }
    
}