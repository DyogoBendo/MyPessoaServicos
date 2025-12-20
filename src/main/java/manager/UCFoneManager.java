package manager;

import dao.DddDAO;
import dao.DdiDAO;
import unioeste.apoio.bd.ConexaoBD;
import unioeste.geral.pessoa.bo.DDD;
import unioeste.geral.pessoa.bo.DDI;

import java.sql.Connection;
import java.util.List;

public class UCFoneManager {
    private final ConexaoBD conexaoBD;

    public UCFoneManager() {
        this.conexaoBD = new ConexaoBD();
    }

    public List<DDD> obterDDDs() throws Exception{
        List<DDD> ddds;
        try(Connection conexao = conexaoBD.getConexaoBD()){
            DddDAO dddDAO = new DddDAO(conexao);

            conexao.setAutoCommit(false);

            ddds = dddDAO.obterDDDs();
            conexao.commit();
        }

        return ddds;
    }

    public List<DDI> obterDDIs() throws Exception{
        List<DDI> ddis;
        try(Connection conexao = conexaoBD.getConexaoBD()){
            DdiDAO dddDAO = new DdiDAO(conexao);

            conexao.setAutoCommit(false);

            ddis = dddDAO.obterDDIs();
            conexao.commit();
        }

        return ddis;
    }
}
