public class Animal {
    private int id;
    private String nome;
    private String especie;
    private String dataNascimento;
    private String sexo;
    private int habitatId;

    public Animal(int id, String nome, String especie, String dataNascimento, String sexo, int habitatId) {
        this.id = id; this.nome = nome; this.especie = especie;
        this.dataNascimento = dataNascimento; this.sexo = sexo; this.habitatId = habitatId;
    }

    public Animal(String nome, String especie, String dataNascimento, String sexo, int habitatId) {
        this.nome = nome; this.especie = especie;
        this.dataNascimento = dataNascimento; this.sexo = sexo; this.habitatId = habitatId;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public String getDataNascimento() { return dataNascimento; }
    public String getSexo() { return sexo; }
    public int getHabitatId() { return habitatId; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setHabitatId(int habitatId) { this.habitatId = habitatId; }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Espécie: " + especie + " | Nasc.: " + dataNascimento + " | Sexo: " + sexo + " | HabitatID: " + habitatId;
    }
}
