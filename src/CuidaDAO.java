import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CuidaDAO {

    public CuidaDAO() {
        criarTabela();
    }

    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS Cuida (" +
                "animal_id INTEGER, " +
                "funcionario_id INTEGER, " +
                "PRIMARY KEY (animal_id, funcionario_id), " +
                "FOREIGN KEY (animal_id) REFERENCES Animais(animal_id), " +
                "FOREIGN KEY (funcionario_id) REFERENCES Funcionarios(funcionario_id))";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro criar tabela Cuida: " + e.getMessage());
        }
    }

    public void atribuir(int animalId, int funcId) {
        String sql = "INSERT OR IGNORE INTO Cuida(animal_id,funcionario_id) VALUES(?,?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement p = conn.prepareStatement(sql)) {
            p.setInt(1,animalId);
            p.setInt(2,funcId);
            p.executeUpdate();
            System.out.println("Atribuição salva.");
        } catch (SQLException e) {
            System.out.println("Erro atribuir cuida: " + e.getMessage());
        }
    }

    public List<String> listar() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT c.animal_id, a.nome as animal, c.funcionario_id, f.nome as funcionario FROM Cuida c " +
                "LEFT JOIN Animais a ON a.animal_id = c.animal_id " +
                "LEFT JOIN Funcionarios f ON f.funcionario_id = c.funcionario_id";
        try (Connection conn = Conexao.conectar();
             Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                list.add("Animal: " + rs.getString("animal") + " (" + rs.getInt("animal_id") + ") - Func: " + rs.getString("funcionario") + " (" + rs.getInt("funcionario_id") + ")");
            }
        } catch (SQLException e) {
            System.out.println("Erro listar cuida: " + e.getMessage());
        }
        return list;
    }
}
