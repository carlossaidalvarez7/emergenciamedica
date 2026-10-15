package emergenciamedica.facturacion;

import java.time.YearMonth;
import java.util.Objects;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.ImporteInvalidoException;

public class Factura{

    private YearMonth periodoMensual;
    private Double importeTotal;
    private EstadoFactura estado;


    public Factura(YearMonth periodoMensual , Double importeTotal , EstadoFactura estado){

        if(periodoMensual == null){
            throw new DatoObligatorioFaltanteException("El período mensual es obligatorio");
        }

        if(importeTotal == null || importeTotal < 0 ){
            throw new ImporteInvalidoException("El importe de la factura no puede ser un valor negativo");
        }

        this.periodoMensual = periodoMensual;
        this.importeTotal = importeTotal;
        this.estado = estado;
        //this.estado = EstadoFactura.PENDIENTE;
    }

    public Factura(YearMonth periodoMensual, Double importeTotal){

        this(periodoMensual, importeTotal, EstadoFactura.PENDIENTE);
    
    }

    // METODO EQUALS
    @Override  // sobreescribo a todos los metodos equals porque derivan de la clase Object
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        Factura facturaEquals  = (Factura) obj; //casteo 
        return this.getPeriodoMensual().equals(facturaEquals.getPeriodoMensual());
    }

    @Override
    public int hashCode(){
        return Objects.hash(periodoMensual);
    }

    public void marcarComoPagada(){
        this.estado = EstadoFactura.PAGADA;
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