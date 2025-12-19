package col;

import unioeste.geral.pessoa.bo.DDD;
import unioeste.geral.pessoa.bo.DDI;
import unioeste.geral.pessoa.bo.Fone;

public class FoneCol {
    private final DdiCol ddiCol;
    private final DddCol dddCol;

    public FoneCol() {
        this.ddiCol = new DdiCol();
        this.dddCol = new DddCol();
    }

    public boolean validarNroFone(String nroFone){
        return nroFone != null && !nroFone.isBlank();
    }

    public boolean validarDDD(DDD ddd){
        return dddCol.validarDdd(ddd);
    }

    public boolean validarDDI(DDI ddi){
        return ddiCol.validarDdi(ddi);
    }

    public boolean validarFone(Fone fone){
        return fone != null && validarDDD(fone.getDdd()) && validarDDI(fone.getDdi()) && validarNroFone(fone.getNumero());
    }

    public boolean validarIdDDD(DDD ddd){
        return ddd != null && ddd.getId() != null;
    }

    public boolean validarIdDDI(DDI ddi){
        return ddi != null && ddi.getId() != null;
    }

    public boolean validarFoneForm(Fone fone){
        return fone != null && validarIdDDD(fone.getDdd()) && validarIdDDI(fone.getDdi()) && validarNroFone(fone.getNumero());
    }
}
