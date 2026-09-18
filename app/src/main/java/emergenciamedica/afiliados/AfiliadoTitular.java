package emergenciamedica.afiliados;

import java.util.ArrayList;
import java.util.List;

import emergenciamedica.facturacion.Factura;

public class AfiliadoTitular extends Persona{
    
    private String numeroAfiliado;
    private Double tarifaBase;
    private Double tarifaFamiliar;
    private List<IntegranteFamiliar> grupoFamiliar; 
    private List<Factura> historialFacturas;

    public AfiliadoTitular(String apellido , String nombre , String dni , String numeroAfiliado , Double tarifaBase , Double tarifaFamiliar){

        super(apellido , nombre , dni);

        this.numeroAfiliado = numeroAfiliado;
        this.tarifaBase = tarifaBase;
        this.tarifaFamiliar = tarifaFamiliar;
        this.grupoFamiliar = new ArrayList<>();
        this.historialFacturas = new ArrayList<>();
        
    }

}
