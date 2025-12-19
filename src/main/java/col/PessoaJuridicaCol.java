package col;

import unioeste.geral.pessoa.bo.PessoaJuridica;

public class PessoaJuridicaCol {
    private final PessoaCol pessoaCol;
    public PessoaJuridicaCol(){
        this.pessoaCol = new PessoaCol();
    }

    public boolean validarCNPJ(String cnpj){
        return cnpj != null && !cnpj.isBlank();
    }

    public boolean validarPessoaJuridica(PessoaJuridica pessoaJuridica) {
        return  pessoaJuridica != null &&
                pessoaCol.validarPessoa(pessoaJuridica) &&
                validarCNPJ(pessoaJuridica.getCnpj());
    }

    public boolean validarPessoaJuridicaForm(PessoaJuridica pessoaJuridica) {
        return  pessoaJuridica != null &&
                pessoaCol.validarPessoaForm(pessoaJuridica) &&
                validarCNPJ(pessoaJuridica.getCnpj());
    }
}
