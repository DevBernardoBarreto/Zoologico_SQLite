public class Habitat {
    private int id;
    private String nome;
    private String tipoAmbiente;
    private double areaM2;
    private int capacidadeMaxAnimais;

    public Habitat(int id, String nome, String tipoAmbiente, double areaM2, int capacidadeMaxAnimais) {
        this.id = id; this.nome = nome; this.tipoAmbiente = tipoAmbiente;
        this.areaM2 = areaM2; this.capacidadeMaxAnimais = capacidadeMaxAnimais;
    }

    public Habitat(String nome, String tipoAmbiente, double areaM2, int capacidadeMaxAnimais) {
        this.nome = nome; this.tipoAmbiente = tipoAmbiente;
        this.areaM2 = areaM2; this.capacidadeMaxAnimais = capacidadeMaxAnimais;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTipoAmbiente() { return tipoAmbiente; }
    public double getAreaM2() { return areaM2; }
    public int getCapacidadeMaxAnimais() { return capacidadeMaxAnimais; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setTipoAmbiente(String tipoAmbiente) { this.tipoAmbiente = tipoAmbiente; }
    public void setAreaM2(double areaM2) { this.areaM2 = areaM2; }
    public void setCapacidadeMaxAnimais(int c) { this.capacidadeMaxAnimais = c; }

    @Override
    public String toString() {
        return id + " - " + nome + " (" + tipoAmbiente + ")";
    }
}
