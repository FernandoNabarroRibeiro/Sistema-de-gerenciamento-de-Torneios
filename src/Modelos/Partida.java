package Modelos;

public class Partida {
    private Equipe equipeCasa;
    private Equipe equipeVisitante;
    private int golsCasa;
    private int golsVisitante;
    private boolean finalizada;


    public Partida(Equipe equipeCasa, Equipe equipeVisitante) {
        if (equipeCasa == null || equipeVisitante == null) {
            throw new IllegalArgumentException("As equipes não pode ser nulas.");
        }
        if (equipeCasa == equipeVisitante) {
            throw new IllegalArgumentException("As equipes não podem ser iguais!");
        }
        this.equipeCasa = equipeCasa;
        this.equipeVisitante = equipeVisitante;
    }

    public void registrarResultado(int golsCasa, int golsVisitante) {
        if (golsCasa < 0 || golsVisitante < 0) {
            throw new IllegalArgumentException("Os gols não podem ser negativos.");
        }
        if (finalizada) {
            throw new IllegalStateException("Partida ja finalizada.");
        }
        this.golsCasa = golsCasa;
        this.golsVisitante = golsVisitante;
        this.finalizada = true;
    }

    public Equipe getEquipeCasa() {
        return equipeCasa;
    }

    public Equipe getEquipeVisitante() {
        return equipeVisitante;
    }

    public int getGolsCasa() {
        return golsCasa;
    }

    public int getGolsVisitante() {
        return golsVisitante;
    }

    public boolean isFinalizada() {
        return finalizada;
    }
}
