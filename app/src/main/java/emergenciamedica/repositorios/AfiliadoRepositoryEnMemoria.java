package emergenciamedica.repositorios;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import emergenciamedica.afiliados.AfiliadoTitular;

public class AfiliadoRepositoryEnMemoria implements AfiliadoRepository{

    private final ArrayList<AfiliadoTitular> afiliados = new ArrayList<>();

    @Override
    public void agregar(AfiliadoTitular afiliado){

        if(afiliado == null){
            
            throw new IllegalArgumentException("Afiliado obligatorio");
        
        }

        String dni = afiliado.getDni();

        if(buscarPorDni(dni).isEmpty()){
            
            afiliados.add(afiliado);
        
        }
        else{
            
            throw new IllegalArgumentException("Ya existe un afiliado con el DNI proporcionado");

        }

    }

    @Override
    public Optional<AfiliadoTitular> buscarPorDni(String dni){

        for(AfiliadoTitular afi : afiliados){

            if(afi.getDni().equals(dni)){

                return Optional.of(afi); 

            }

        }

        return Optional.empty(); 

    }

    @Override
    public List<AfiliadoTitular> listar(){

        return new ArrayList<>(afiliados); 

    }

    @Override
    public boolean eliminar(String dni){

        Optional<AfiliadoTitular> afiliadoOpt = buscarPorDni(dni);

        if(afiliadoOpt.isPresent()){

            return afiliados.remove(afiliadoOpt.get());

        }

        return false;

    }

    @Override
    public List<AfiliadoTitular> listarEnMora(){

        List<AfiliadoTitular> morosos = new ArrayList<>();
        for(AfiliadoTitular afi : afiliados){

            if(!afi.puedeSolicitarAsistencia()){

                morosos.add(afi);

            }

        }

        return morosos;

    }
    
}