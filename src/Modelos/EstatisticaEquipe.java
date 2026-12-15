package Modelos;

public class EstatisticaEquipe {

    private Equipe equipe;
    private int pontos;
    private int vitorias;
    private int empates;
    private int derrotas;
    private int golsMarcados;
    private int golsSofridos;

    public EstatisticaEquipe(Equipe equipe) {
        if (equipe == null) {
            throw new IllegalArgumentException("Equipe não pode ser nulo.");
        }
        this.equipe = equipe;
    }

    public void registrarVitoria() {
        this.vitorias++;
        pontos += 3;
    }

    public void registrarEmpate() {
        this.empates++;
        pontos += 1;
    }

    public void registrarDerrota() {
        this.derrotas++;
    }

    public void registrarGols(int golsMarcados, int golsSofridos) {
        if (golsMarcados < 0 || golsSofridos < 0) {
            throw new IllegalArgumentException("Não pode ser negativo!");
        }
        this.golsMarcados += golsMarcados;
        this.golsSofridos += golsSofridos;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public int getPontos() {
        return pontos;
    }

    public int getVitorias() {
        return vitorias;
    }

    public int getEmpates() {
        return empates;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public int getGolsMarcados() {
        return golsMarcados;
    }

    public int getGolsSofridos() {
        return golsSofridos;
    }

    public int getSaldoGols() {
        return this.golsMarcados - this.golsSofridos;

    }
}
