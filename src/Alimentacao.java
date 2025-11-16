public class Alimentacao {
    private int id;
    private int animalId;
    private String tipoAlimento;
    private double quantidadeGramas;
    private String horario;

    public Alimentacao(int id, int animalId, String tipoAlimento, double quantidadeGramas, String horario) {
        this.id = id; this.animalId = animalId; this.tipoAlimento = tipoAlimento;
        this.quantidadeGramas = quantidadeGramas; this.horario = horario;
    }

    public Alimentacao(int animalId, String tipoAlimento, double quantidadeGramas, String horario) {
        this.animalId = animalId; this.tipoAlimento = tipoAlimento;
        this.quantidadeGramas = quantidadeGramas; this.horario = horario;
    }

    public int getId() { return id; }
    public int getAnimalId() { return animalId; }
    public String getTipoAlimento() { return tipoAlimento; }
    public double getQuantidadeGramas() { return quantidadeGramas; }
    public String getHorario() { return horario; }


    @Override
    public String toString() {
        return "ID: " + id + " | AnimalID: " + animalId + " | " + tipoAlimento + " - " + quantidadeGramas + "g @" + horario;
    }
}
