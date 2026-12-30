
package Modelos;

import Enumerações.Modalidade;

import java.util.ArrayList;
import java.util.List;

public class Campeonato {

    private String nome;
    private Modalidade modalidade;
    private List<Equipe> equipes;
    private List<Partida> partidas;

    public Campeonato(String nome, Modalidade modalidade) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome Invalido de Campeonato!");
        }

        if (modalidade == null) {
            throw new IllegalArgumentException("Modalidade não pode ser Nulo!");
        }

        this.modalidade = modalidade;
        this.nome = nome;
        this.equipes = new ArrayList<>();
        this.partidas = new ArrayList<>();
    }

    public void adicionarEquipe(Equipe equipe) {
        if (equipe == null) {
            throw new IllegalArgumentException("Equipe não pode ser Nulo!");
        }

        if (this.equipes.contains(equipe)) {
            System.out.println("Equipe já Existente!");
            return;
        }

        this.equipes.add(equipe);
    }

    public void adicionarPartida(Partida partida) {
        if (partida == null) {
            throw new IllegalArgumentException("Partida não pode ser Nula!");
        }

        if (this.partidas.contains(partida)) {
            System.out.println("Partida já existente!");
            return;
        }

        this.partidas.add(partida);
    }

    public String getNome() {
        return nome;
    }

    public Modalidade getModalidade() {
        return modalidade;
    }

    public List<Equipe> getEquipes() {
        return List.copyOf(equipes);
    }

    public List<Partida> getPartidas() {
        return List.copyOf(partidas);
    }
}
