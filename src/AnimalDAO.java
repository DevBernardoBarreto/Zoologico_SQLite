import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    public AnimalDAO() {
        criarTabela();
    }

    private void criarTabela() {
        String sql = "CREATE TABLE IF NOT EXISTS Animais (" +
                "animal_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nome TEXT NOT NULL, " +
                "especie TEXT NOT NULL, " +
                "data_nascimento TEXT, " +
                "sexo TEXT, " +
                "habitat_id INTEGER, " +
                "FOREIGN KEY (habitat_id) REFERENCES Habitats(habitat_id))";
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            // ensure column exists if older DB lacks it - attempt to add safely
            try (Statement s2 = conn.createStatement()) {
                s2.execute("ALTER TABLE Animais ADD COLUMN habitat_id INTEGER");
            } catch (SQLException ignore) {}
        } catch (SQLException e) {
            System.out.println("Erro criar tabela Animais: " + e.getMessage());
        }
    }

    public void inserir(Animal a) {
        String sql = "INSERT INTO Animais(nome,especie,data_nascimento,sexo,habitat_id) VALUES(?,?,?,?,?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement p = conn.prepareStatement(sql)) {
            p.setString(1,a.getNome());
            p.setString(2,a.getEspecie());
            p.setString(3,a.getDataNascimento());
            p.setString(4,a.getSexo());
            p.setInt(5,a.getHabitatId());
            p.executeUpdate();
            System.out.println("Animal inserido.");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public List<Animal> listar() {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT * FROM Animais";
        try (Connection conn = Conexao.conectar();
             Statement s = conn.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Animal(rs.getInt("animal_id"),
                        rs.getString("nome"),
                        rs.getString("especie"),
                        rs.getString("data_nascimento"),
                        rs.getString("sexo"),
                        rs.getInt("habitat_id")));
            }
        } catch (SQLException e) {
            System.out.println("Erro listar animais: " + e.getMessage());
        }
        return lista;
    }

    public void atualizar(Animal a) {
        String sql = "UPDATE Animais SET nome=?, especie=?, data_nascimento=?, sexo=?, habitat_id=? WHERE animal_id=?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement p = conn.prepareStatement(sql)) {
            p.setString(1,a.getNome());
            p.setString(2,a.getEspecie());
            p.setString(3,a.getDataNascimento());
            p.setString(4,a.getSexo());
            p.setInt(5,a.getHabitatId());
            p.setInt(6,a.getId());
            p.executeUpdate();
            System.out.println("Animal atualizado.");
        } catch (SQLException e) {
            System.out.println("Erro atualizar animal: " + e.getMessage());
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM Animais WHERE animal_id=?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement p = conn.prepareStatement(sql)) {
            p.setInt(1,id);
            p.executeUpdate();
            System.out.println("Animal removido.");
        } catch (SQLException e) {
            System.out.println("Erro deletar animal: " + e.getMessage());
        }
    }
}
