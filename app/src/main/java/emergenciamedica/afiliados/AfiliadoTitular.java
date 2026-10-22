package emergenciamedica.afiliados;

import java.util.ArrayList;
import java.util.List;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.ImporteInvalidoException;
import emergenciamedica.facturacion.EstadoFactura;
import emergenciamedica.facturacion.Factura;

public class AfiliadoTitular extends Persona{
    
    private String numeroAfiliado;
    private Double tarifaBase;
    private Double tarifaFamiliar;
    private List<IntegranteFamiliar> grupoFamiliar; 
    private List<Factura> historialFacturas;
    //private List<Solicitud> solicitud; // atributo para la relacion de asocicacion con clase Solicitud

    public AfiliadoTitular(String apellido , String nombre , String dni , String numeroAfiliado , Double tarifaBase , 
        Double tarifaFamiliar){
        super(apellido , nombre , dni);

        if(numeroAfiliado == null || numeroAfiliado.isBlank()){

            throw new DatoObligatorioFaltanteException("El número de afiliado es obligatorio");
        }
        if(tarifaBase == null || tarifaBase < 0 || tarifaFamiliar == null || tarifaFamiliar < 0){

            throw new ImporteInvalidoException("Las tarifas son obligatorias y no pueden ser negativas");

        }

        this.numeroAfiliado = numeroAfiliado;
        this.tarifaBase = tarifaBase;
        this.tarifaFamiliar = tarifaFamiliar;
        this.grupoFamiliar = new ArrayList<>();
        this.historialFacturas = new ArrayList<>();
        //this.solicitud = new ArrayList<>();
        
    }

    //calcular el abono mensual
    public double calcularImporteAbono(){

        return this.tarifaBase + (this.grupoFamiliar.size() * this.tarifaFamiliar);

    }

    public boolean puedeSolicitarAsistencia(){

        int facturasImpagas = 0; 

        for(Factura f : historialFacturas){

            if(f.getEstado() == EstadoFactura.PENDIENTE){

                facturasImpagas++;

            }

        }

        return facturasImpagas <= 2;

    }

    public boolean perteneceAlGrupo(Persona persona){

        if(this.equals(persona)){

            return true; // Es el mismo afiliado titular

        }
        for(IntegranteFamiliar familiar : this.grupoFamiliar){

            if(familiar.equals(persona)){

                return true; // Es uno de sus familiares

        }

    }

        return false;

    }

    /*GETTERS*/
    public String getNumeroAfiliado(){

        return this.numeroAfiliado;

    }
    public Double getTarifaBase(){

        return this.tarifaBase;

    }
    public Double getTarifaFamiliar(){

        return this.tarifaFamiliar;

    }
    public List<IntegranteFamiliar> getGrupoFamiliar(){

        return this.grupoFamiliar;

    }
    public List<Factura> getHistorialFacturas(){

        return this.historialFacturas;

    }

    /*SETTERS*/
    public void setNumeroAfiliado(String numeroAfiliado){

        this.numeroAfiliado = numeroAfiliado;

    }
    public void setTarifaBase(Double tarifaBase){

        this.tarifaBase = tarifaBase;

    }
    public void setTarifaFamiliar(Double tarifaFamiliar){

        this.tarifaFamiliar = tarifaFamiliar;

    }
    public void agregarFamiliar(IntegranteFamiliar familiar){

        this.grupoFamiliar.add(familiar);

    }
    public void agregarFactura(Factura nuevaFactura){

        this.historialFacturas.add(nuevaFactura);

    }

}