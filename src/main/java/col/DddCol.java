package col;

import unioeste.geral.pessoa.bo.DDD;

public class DddCol {
    public boolean validarId(Long id){
        return id != null && id > 0;
    }

    public boolean validarCodigo(String codigo){
        return codigo != null && !codigo.isBlank();
    }

    public boolean validarDdd(DDD ddd){
        return ddd != null && validarId(ddd.getId()) && validarCodigo(ddd.getCodigo());
    }
}
