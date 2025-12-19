package col;

import unioeste.geral.pessoa.bo.DDI;

public class DdiCol {
    public boolean validarId(Long id){
        return id != null && id > 0;
    }

    public boolean validarCodigo(String codigo){
        return codigo != null && !codigo.isBlank();
    }

    public boolean validarDdi(DDI ddi){
        return ddi != null && validarId(ddi.getId()) && validarCodigo(ddi.getCodigo());
    }
}
