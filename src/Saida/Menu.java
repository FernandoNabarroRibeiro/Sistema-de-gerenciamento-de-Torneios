package Saida;

import java.util.Scanner;

public class Menu {

    public int exibirMenu() {

        System.out.println("=======================");
        System.out.println("         MENU          ");
        System.out.println("=======================");

        System.out.println("1 - Cadastrar equipe");
        System.out.println("2 - Cadastrar campeonato");
        System.out.println("3 - Registrar partida");
        System.out.println("4 - Registrar resultado");
        System.out.println("5 - Exibir classificação");
        System.out.println("0 - Sair");

        System.out.println("Escolha uma opção: ");
        Scanner sc = new Scanner(System.in);
        int opcao = sc.nextInt();
        return opcao;
    }
}
