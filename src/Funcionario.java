public class Funcionario {
    private int id;
    private String nome;
    private String cargo;
    private String dataContratacao;
    private double salario;

    public Funcionario(int id, String nome, String cargo, String dataContratacao, double salario) {
        this.id = id; this.nome = nome; this.cargo = cargo;
        this.dataContratacao = dataContratacao; this.salario = salario;
    }

    public Funcionario(String nome, String cargo, String dataContratacao, double salario) {
        this.nome = nome; this.cargo = cargo;
        this.dataContratacao = dataContratacao; this.salario = salario;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCargo() { return cargo; }
    public String getDataContratacao() { return dataContratacao; }
    public double getSalario() { return salario; }

    @Override
    public String toString() {
        return id + " - " + nome + " (" + cargo + ")";
    }
}
