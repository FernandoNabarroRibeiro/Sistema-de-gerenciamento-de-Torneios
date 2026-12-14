package Modelos;

import java.util.ArrayList;
import java.util.List;

public class Equipe {


    // LIST = CONTRATO
    // ARRAY LIST = IMPLEMENTACAO QUE CUMPRE ESTE CONTRATO

    private String nomeEquipe;

    private List<Jogador> jogadores;

    public Equipe(String nomeEquipe) {
        //verifica se está vazia ou contém somente espaços em branco.
        if (nomeEquipe.isBlank())  {
            throw new IllegalArgumentException("Nome Invalido de Equipe!");
        }
        this.nomeEquipe = nomeEquipe;
        jogadores = new ArrayList<>();
    }


    public void adicionarJogador(Jogador jogador) {
        if (jogador == null) {
            throw new IllegalArgumentException("Jogador não pode ser nulo!");
        }
        if (jogadores.contains(jogador)) {
            System.out.println("Cadastro Duplicado, Impedido!");
            return;
        }
        jogadores.add(jogador);
    }

    public List<Jogador> getJogadores() {
        return List.copyOf(jogadores);
    }

    public String getNomeEquipe() {
        return nomeEquipe;
    }
}
