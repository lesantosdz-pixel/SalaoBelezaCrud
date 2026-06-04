package conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClienteDAO {

    public void salvar(Cliente cliente) {

        String sql =
            "INSERT INTO cliente(nome, cpf, telefone) VALUES(?,?,?)";

        try (
            Connection con = Conexao.getConexao();
            PreparedStatement stmt = con.prepareStatement(sql)
        ) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCpf());
            stmt.setString(3, cliente.getTelefone());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}