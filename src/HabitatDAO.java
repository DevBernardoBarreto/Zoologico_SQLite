import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HabitatDAO {

    public HabitatDAO() {
        criarTabela();
        popularPadrao();
    }

    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS Habitats (" +
                "habitat_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL UNIQUE, " +
                "tipo_ambiente TEXT, " +
                "area_m2 REAL, " +
                "capacidade_max_animais INTEGER)";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erro criar tabela Habitats: " + e.getMessage());
        }
    }

    private void popularPadrao() {
        String[] habs = {"Savana Africana","Floresta Tropical","Aquário","Pântano","Deserto","Gelo Polar"};
        String sql = "INSERT OR IGNORE INTO Habitats(nome) VALUES(?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement p = conn.prepareStatement(sql)) {
            for (String h: habs) {
                p.setString(1,h);
                p.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Erro popular habitats: " + e.getMessage());
        }
    }

    public List<Habitat> listar() {
        List<Habitat> lista = new ArrayList<>();
        String sql = "SELECT * FROM Habitats";
        try (Connection conn = Conexao.conectar();
             Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Habitat(rs.getInt("habitat_id"),
                        rs.getString("nome"),
                        rs.getString("tipo_ambiente"),
                        rs.getDouble("area_m2"),
                        rs.getInt("capacidade_max_animais")));
            }
        } catch (SQLException e) {
            System.out.println("Erro listar habitats: " + e.getMessage());
        }
        return lista;
    }

    public void inserir(Habitat h) {
        String sql = "INSERT INTO Habitats(nome,tipo_ambiente,area_m2,capacidade_max_animais) VALUES(?,?,?,?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement p = conn.prepareStatement(sql)) {
            p.setString(1,h.getNome());
            p.setString(2,h.getTipoAmbiente());
            p.setDouble(3,h.getAreaM2());
            p.setInt(4,h.getCapacidadeMaxAnimais());
            p.executeUpdate();
            System.out.println("Habitat inserido.");
        } catch (SQLException e) {
            System.out.println("Erro inserir habitat: " + e.getMessage());
        }
    }
}
