package Modelos;

public class Jogador {

    //Informações dos jogadores

    private String nome;
    private String nickname;
    private int idade;

    public String getNome() {
        return nome;
    }

    public String getNickname() {
        return nickname;
    }

    public int getIdade() {
        return idade;
    }

    public Jogador(String nome, String nickname, int idade) {
        if (nome == null) {
            throw new IllegalArgumentException("Nome Invalido!");
        }
        if (nickname == null) {
            throw new IllegalArgumentException("Nickname Invalido!");
        }
        if (idade < 0) {
            throw new IllegalArgumentException("Idade Invalido!");
        }
        this.nome = nome;
        this.nickname = nickname;
        this.idade = idade;
    }


}
