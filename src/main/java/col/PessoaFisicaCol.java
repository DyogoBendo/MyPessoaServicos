package col;

import unioeste.geral.pessoa.bo.PessoaFisica;

public class PessoaFisicaCol {
    private final PessoaCol pessoaCol;

    public PessoaFisicaCol() {
        this.pessoaCol = new PessoaCol();
    }
    public boolean validarCPF(String cpf){
        return cpf != null && !cpf.isBlank();
    }
    public boolean validarPrimeiroNome(String nome){
        return nome != null && !nome.isBlank();
    }
    public boolean validarSobreNome(String nome){
        return nome != null && !nome.isBlank();
    }

    public boolean validarPessoaFisica(PessoaFisica pessoaFisica) {
        return  pessoaFisica != null &&
                pessoaCol.validarPessoa(pessoaFisica) &&
                validarPrimeiroNome(pessoaFisica.getPrimeiroNome()) &&
                validarSobreNome(pessoaFisica.getSobreNome()) &&
                validarCPF(pessoaFisica.getCpf());
    }

    public boolean validarPessoaFisicaForm(PessoaFisica pessoaFisica) {
        return  pessoaFisica != null &&
                validarPrimeiroNome(pessoaFisica.getPrimeiroNome()) &&
                validarSobreNome(pessoaFisica.getSobreNome()) &&
                validarCPF(pessoaFisica.getCpf());
    }
}
