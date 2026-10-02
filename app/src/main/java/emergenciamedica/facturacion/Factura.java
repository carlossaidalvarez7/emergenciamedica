package emergenciamedica.facturacion;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class Factura{

    private YearMonth periodoMensual;
    private Double importeTotal;
    private EstadoFactura estado;
    private List<Pago> pagos;       //      atributo para la relacion 1 a muchos con Pago

    public Factura(YearMonth periodoMensual , Double importeTotal , EstadoFactura estado){

        this.periodoMensual = periodoMensual;
        this.importeTotal = importeTotal;
        this.estado = estado;
        this.pagos = new ArrayList<>();

    }

    public YearMonth getPeriodoMensual(){

        return periodoMensual;

    }
    public Double getImporteTotal(){
        
        return importeTotal;
    
    }
    public EstadoFactura getEstado(){
        
        return estado;
    
    }
    public List<Pago> getPagos(){ 
        
        return pagos; 
    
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

    /*
    public void agregarPago(Pago pago){

        this.pagos.add(pago);

    }
    */

}