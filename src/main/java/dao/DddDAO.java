package dao;

import unioeste.geral.pessoa.bo.DDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DddDAO {
    private final Connection conexao;

    public DddDAO(Connection conexao) {
        this.conexao = conexao;
    }

    private DDD criarDDD(ResultSet rs) throws Exception {
        Long id = rs.getLong("id");
        String codDDD = rs.getString("cod_ddd");
        return new DDD(id, codDDD);
    }

    public DDD obterDDDPorId(Long id) throws Exception {
        String sql = "SELECT * FROM ddd WHERE id = ?";
        DDD ddd = null;
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    ddd = criarDDD(rs);
                }
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter DDD com o id " + id + ": " + e.getMessage());
        }
        return ddd;
    }
}
