import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    public FuncionarioDAO() {
        criarTabela();
    }

    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS Funcionarios (" +
                "funcionario_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "cargo TEXT, " +
                "data_contratacao TEXT, " +
                "salario REAL)";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro criar tabela Funcionarios: " + e.getMessage());
        }
    }

    public void inserir(Funcionario f) {
        String sql = "INSERT INTO Funcionarios(nome,cargo,data_contratacao,salario) VALUES(?,?,?,?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement p = conn.prepareStatement(sql)) {
            p.setString(1,f.getNome());
            p.setString(2,f.getCargo());
            p.setString(3,f.getDataContratacao());
            p.setDouble(4,f.getSalario());
            p.executeUpdate();
            System.out.println("Funcionario inserido.");
        } catch (SQLException e) {
            System.out.println("Erro inserir funcionario: " + e.getMessage());
        }
    }

    public List<Funcionario> listar() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM Funcionarios";
        try (Connection conn = Conexao.conectar();
             Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Funcionario(rs.getInt("funcionario_id"),
                        rs.getString("nome"),
                        rs.getString("cargo"),
                        rs.getString("data_contratacao"),
                        rs.getDouble("salario")));
            }
        } catch (SQLException e) {
            System.out.println("Erro listar funcionarios: " + e.getMessage());
        }
        return lista;
    }
}
