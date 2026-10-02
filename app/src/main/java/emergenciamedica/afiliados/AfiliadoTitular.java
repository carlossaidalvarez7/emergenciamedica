package emergenciamedica.afiliados;

import java.util.ArrayList;
import java.util.List;

import emergenciamedica.asistencias.Solicitud;
import emergenciamedica.facturacion.Factura;

public class AfiliadoTitular extends Persona{
    
    private String numeroAfiliado;
    private Double tarifaBase;
    private Double tarifaFamiliar;
    private List<IntegranteFamiliar> grupoFamiliar; 
    private List<Factura> historialFacturas;
    private List<Solicitud> solicitud; // atributo para la relacion de asocicacion con clase Solicitud

    public AfiliadoTitular(String apellido , String nombre , String dni , String numeroAfiliado , Double tarifaBase , 
        Double tarifaFamiliar){

        super(apellido , nombre , dni);
        this.numeroAfiliado = numeroAfiliado;
        this.tarifaBase = tarifaBase;
        this.tarifaFamiliar = tarifaFamiliar;
        this.grupoFamiliar = new ArrayList<>();
        this.historialFacturas = new ArrayList<>();
        this.solicitud = new ArrayList<>();
        
    }

    public String getNumeroAfiliado(){

        return this.numeroAfiliado;

    }
    public Double getTarifaBase(){

        return this.tarifaBase;

    }
    public Double gettarifaFamiliar(){

        return this.tarifaFamiliar;

    }
    public List<IntegranteFamiliar> getGrupoFamiliar(){

        return this.grupoFamiliar;

    }
    public List<Factura> getHistorialFacturas(){
    
        return this.historialFacturas;
    
    }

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

    /*
    public void agregarFamiliar(IntegranteFamiliar familiar){

        this.grupoFamiliar.add(familiar);
    
    }
    public void agregarFactura(Factura nuevaFactura){

        this.historialFacturas.add(nuevaFactura);

    }
    
    */

}