package col;

import unioeste.geral.endereco.bo.EnderecoEspecifico;
import unioeste.geral.pessoa.bo.DDD;
import unioeste.geral.pessoa.bo.Email;
import unioeste.geral.pessoa.bo.Fone;
import unioeste.geral.pessoa.bo.Pessoa;

import java.util.List;

public class PessoaCol {
    private final EnderecoEspecificoCol enderecoEspecificoCol;
    private final FoneCol foneCol;
    private final EmailCol emailCol;

    public PessoaCol() {
        this.enderecoEspecificoCol = new EnderecoEspecificoCol();
        this.foneCol = new FoneCol();
        this.emailCol = new EmailCol();
    }

    public boolean validarId(Long id){
        return id != null && id > 0;
    }
    public boolean validarNome(String nome){
        return nome != null && !nome.isBlank();
    }
    public boolean validarNomeSocial(String nome){
        return nome != null && !nome.isBlank();
    }
    public boolean validarEndereco(EnderecoEspecifico enderecoEspecifico){
        return enderecoEspecificoCol.validarEnderecoEspecifico(enderecoEspecifico);
    }

    public boolean validarFones(List<Fone> fones){
        for(Fone fone:fones){
            if(!foneCol.validarFone(fone)) return false;
        }
        return true;
    }

    public boolean validarEmails(List<Email> emails){
        for(Email email:emails){
            if(!emailCol.validarEmail(email)) return false;
        }
        return true;
    }

    public boolean validarPessoa(Pessoa pessoa){
        return  pessoa != null &&
                validarId(pessoa.getId()) &&
                validarEndereco(pessoa.getEnderecoResidencial()) &&
                validarFones(pessoa.getFones()) &&
                validarEmails(pessoa.getEmails()) &&
                validarNome(pessoa.getNome()) &&
                validarNomeSocial(pessoa.getNomeSocial());
    }

    public boolean validarEnderecoResidencialForm(EnderecoEspecifico enderecoEspecifico){
        return enderecoEspecificoCol.validarEnderecoEspecificoForm(enderecoEspecifico);
    }

    public boolean validarFonesForm(List<Fone> fones){
        for(Fone fone:fones){
            if(!foneCol.validarFoneForm(fone)) return false;
        }
        return true;
    }

    public boolean validarPessoaForm(Pessoa pessoa){
        return  pessoa != null &&
                validarEnderecoResidencialForm(pessoa.getEnderecoResidencial()) &&
                validarFonesForm(pessoa.getFones()) &&
                validarEmails(pessoa.getEmails()) &&
                validarNome(pessoa.getNome()) &&
                validarNomeSocial(pessoa.getNomeSocial());
    }
}
