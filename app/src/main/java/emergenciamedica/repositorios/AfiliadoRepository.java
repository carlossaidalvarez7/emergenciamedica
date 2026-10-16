package emergenciamedica.repositorios;

import java.util.List;
import java.util.Optional;

import emergenciamedica.afiliados.AfiliadoTitular;

public interface AfiliadoRepository{
    
    void agregar(AfiliadoTitular afiliado);
    
    Optional<AfiliadoTitular> buscarPorDni(String dni);
    
    List<AfiliadoTitular> listar();
    
    boolean eliminar(String dni);
    
    List<AfiliadoTitular> listarEnMora();

}