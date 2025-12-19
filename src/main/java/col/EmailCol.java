package col;

import unioeste.geral.pessoa.bo.Email;

public class EmailCol {
    public boolean validarEnderecoEmail(String enderecoEmail){
        return enderecoEmail != null && !enderecoEmail.isBlank();
    }

    public boolean validarEmail(Email email){
        return email != null && validarEnderecoEmail(email.getEnderecoEmail());
    }
}
