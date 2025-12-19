package dao;

import unioeste.geral.pessoa.bo.Email;
import unioeste.geral.pessoa.bo.Fone;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmailDAO {
    private final Connection conexao;
    private final String nomeTabela;
    private final String nomeColunaDono;

    public EmailDAO(Connection conexao, String nomeTabela, String nomeColunaDono) {
        this.conexao = conexao;
        this.nomeTabela = nomeTabela;
        this.nomeColunaDono = nomeColunaDono;
    }

    private Email criarEmail(ResultSet rs) throws Exception {
        String enderecoEmail = rs.getString("endereco_email");
        return new Email(enderecoEmail);
    }

    public List<Email> obterEmails(Long idDono) throws Exception {
        String sql = "SELECT * FROM " + nomeTabela + " WHERE " + nomeColunaDono + " = ?";
        List<Email> emails = new ArrayList<>();
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setLong(1, idDono);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    emails.add(criarEmail(rs));
                }
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter Emails: " + e.getMessage());
        }
        return emails;
    }

    public void inserirEmail(Email email, Long idDono) throws Exception {
        String sql = "INSERT INTO " + nomeTabela + " (" + nomeColunaDono +", endereco_email) VALUES (?, ?)";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setLong(1, idDono);
            pstmt.setString(2, email.getEnderecoEmail());
            int resultado = pstmt.executeUpdate();
            if (resultado == 0) {
                throw new Exception("Erro ao inserir Email: " + email.getEnderecoEmail());
            }
        } catch (Exception e) {
            throw new Exception("Erro ao inserir Email: " + email.getEnderecoEmail());
        }
    }
}
