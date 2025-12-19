package dao;

import unioeste.geral.pessoa.bo.DDD;
import unioeste.geral.pessoa.bo.DDI;
import unioeste.geral.pessoa.bo.Fone;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoneDAO {
    private final Connection conexao;
    private final DddDAO dddDAO;
    private final DdiDAO ddiDao;
    private final String nomeTabela;
    private final String nomeColunaDono;

    public FoneDAO(Connection conexao, String nomeTabela, String nomeColunaDono) {
        this.conexao = conexao;
        this.dddDAO = new DddDAO(conexao);
        this.ddiDao = new DdiDAO(conexao);
        this.nomeTabela = nomeTabela;
        this.nomeColunaDono = nomeColunaDono;
    }

    private Fone criarFone(ResultSet rs) throws Exception {
        String fone = rs.getString("nro_telefone");
        DDD ddd = dddDAO.obterDDDPorId(rs.getLong("id_ddd"));
        DDI ddi = ddiDao.obterDDIPorId(rs.getLong("id_ddi"));
        return new Fone(fone, ddd, ddi);
    }

    public List<Fone> obterFones(Long idDono) throws Exception {
        String sql = "SELECT * FROM " + nomeTabela + " WHERE " + nomeColunaDono + " = ?";
        List<Fone> fones = new ArrayList<>();
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setLong(1, idDono);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    fones.add(criarFone(rs));
                }
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter Fones: " + e.getMessage());
        }
        return fones;
    }

    public void inserirFone(Fone fone, Long idDono) throws Exception {
        String sql = "INSERT INTO " + nomeTabela + " (" + nomeColunaDono +", nro_telefone, id_ddi, id_ddd) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setLong(1, idDono);
            pstmt.setString(2, fone.getNumero());
            pstmt.setLong(3, fone.getDdi().getId());
            pstmt.setLong(4, fone.getDdd().getId());
            int resultado = pstmt.executeUpdate();
            if (resultado == 0) {
                throw new Exception("Erro ao inserir Fone: " + fone.getNumero());
            }
        } catch (Exception e) {
            throw new Exception("Erro ao inserir Fone: " + fone.getNumero());
        }
    }
}
