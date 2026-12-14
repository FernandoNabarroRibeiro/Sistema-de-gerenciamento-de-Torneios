package Modelos;

import Enumerações.Modalidade;

import java.util.ArrayList;
import java.util.List;

public class Campeonato {

    private String nome;
    private Modalidade modalidade;
    private List<Equipe> equipes;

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

    public String getNome() {
        return nome;
    }

    public Modalidade getModalidade() {
        return modalidade;
    }

    public List<Equipe> getEquipes() {
        return List.copyOf(equipes);
    }
}
