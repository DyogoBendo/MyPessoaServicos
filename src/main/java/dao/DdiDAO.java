package dao;

import unioeste.geral.pessoa.bo.DDD;
import unioeste.geral.pessoa.bo.DDI;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DdiDAO {
    private final Connection conexao;

    public DdiDAO(Connection conexao) {
        this.conexao = conexao;
    }

    private DDI criarDDI(ResultSet rs) throws Exception {
        Long id = rs.getLong("id");
        String codDDI = rs.getString("cod_ddi");
        return new DDI(id, codDDI);
    }

    public DDI obterDDIPorId(Long id) throws Exception {
        String sql = "SELECT * FROM ddi WHERE id = ?";
        DDI ddi = null;
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    ddi = criarDDI(rs);
                }
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter DDI com o id " + id + ": " + e.getMessage());
        }
        return ddi;
    }

    public List<DDI> obterDDIs() throws Exception {
        String sql = "SELECT * FROM ddd";
        List<DDI> ddis = new ArrayList<>();
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    ddis.add(criarDDI(rs));
                }
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter DDIs: "+ e.getMessage());
        }
        return ddis;
    }
}
