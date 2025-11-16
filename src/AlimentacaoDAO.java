import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlimentacaoDAO {

    public AlimentacaoDAO() {
        criarTabela();
    }

    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS Alimentacao (" +
                "alimentacao_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "animal_id INTEGER, " +
                "tipo_alimento TEXT, " +
                "quantidade_gramas REAL, " +
                "horario TEXT, " +
                "FOREIGN KEY(animal_id) REFERENCES Animais(animal_id))";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro criar tabela Alimentacao: " + e.getMessage());
        }
    }

    public void inserir(Alimentacao a) {
        String sql = "INSERT INTO Alimentacao(animal_id,tipo_alimento,quantidade_gramas,horario) VALUES(?,?,?,?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement p = conn.prepareStatement(sql)) {
            p.setInt(1,a.getAnimalId());
            p.setString(2,a.getTipoAlimento());
            p.setDouble(3,a.getQuantidadeGramas());
            p.setString(4,a.getHorario());
            p.executeUpdate();
            System.out.println("Registro de alimentação inserido.");
        } catch (SQLException e) {
            System.out.println("Erro inserir alimentacao: " + e.getMessage());
        }
    }

    public List<Alimentacao> listar() {
        List<Alimentacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM Alimentacao";
        try (Connection conn = Conexao.conectar();
             Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Alimentacao(rs.getInt("alimentacao_id"),
                        rs.getInt("animal_id"),
                        rs.getString("tipo_alimento"),
                        rs.getDouble("quantidade_gramas"),
                        rs.getString("horario")));
            }
        } catch (SQLException e) {
            System.out.println("Erro listar alimentacao: " + e.getMessage());
        }
        return lista;
    }
}
