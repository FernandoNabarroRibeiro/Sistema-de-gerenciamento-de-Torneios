package Saida;

import Modelos.EstatisticaEquipe;
import Modelos.Partida;
import Enumerações.Modalidade;
import Modelos.Campeonato;
import Modelos.Equipe;
import Serviços.ClassificacaoService;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    static void main() {

        //ASSOCIACAO COM A CLASSE MENU

        Menu menu = new Menu();

        int opcao = menu.exibirMenu();
        List<Equipe> equipes = new ArrayList<>();
        List<Campeonato> campeonatos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (opcao != 0) {

            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar equipe");

                    System.out.println("Digite o nome da equipe");
                    String nomeEquipe = sc.nextLine();
                    Equipe equipe = new Equipe(nomeEquipe);
                    equipes.add(equipe);
                    System.out.println("Equipe cadastrada com sucesso!");
                    for (Equipe e : equipes) {
                        System.out.println(e.getNomeEquipe());
                    }

                    break;
                case 2:
                    System.out.println("Cadastrar campeonato");

                    if (equipes.isEmpty()) {
                        System.out.println("Cadastre uma equipe antes de criar um campeonato!");
                        break;
                    }

                    System.out.println("Digite o nome do campeonato");
                    String nomeCampeonato = sc.nextLine();

                    System.out.println("Digite a Modalidade do campeonato");
                    String modalidadeTexto = sc.nextLine();

                    Modalidade modalidade = Modalidade.valueOf(modalidadeTexto);

                    Campeonato campeonato = new Campeonato(nomeCampeonato, modalidade);
                    campeonatos.add(campeonato);

                    System.out.println("Escolha uma equipe pelo índice:");

                    int continuar = 1;

                    while (continuar == 1) {

                        for (int i = 0; i < equipes.size(); i++) {
                            System.out.println(i + " - " + equipes.get(i).getNomeEquipe());
                        }

                        int indice = sc.nextInt();

                        if (indice < 0 || indice >= equipes.size()) {
                            System.out.println("Índice inválido! Tente novamente.");
                        } else {
                            campeonato.adicionarEquipe(equipes.get(indice));
                            System.out.println("Equipe adicionada ao campeonato!");
                        }

                        System.out.println("Deseja adicionar outra equipe? (1 - Sim / 0 - Não)");
                        continuar = sc.nextInt();
                    }
                    break;
                    
                case 3:
                    System.out.println("Registar partida");
                    break;
                case 4:
                    System.out.println("Registar resultado");
                    break;
                case 5:
                    System.out.println("Exibir classificação");
                    break;

                default:
                    System.out.println("Opção invalida!");

            }
            opcao = menu.exibirMenu();
        }

        // CRIANDO AS EQUIPES
        Equipe equipe = new Equipe("RedWolf");
        Equipe equipe2 = new Equipe("BlackPanters");
        Equipe equipe3 = new Equipe("Draqons");

        // CRIANDO O CAMPEONATO
        Campeonato campeonato = new Campeonato("Arena Champion", Modalidade.FUTBOL);

        // ADICIONANDO AS EQUIPES NO CAMPEONATO
        campeonato.adicionarEquipe(equipe);
        campeonato.adicionarEquipe(equipe2);
        campeonato.adicionarEquipe(equipe3);

        //CRIANDO PARTIDAS DO CAMPEONATO
        Partida partida1 = new Partida(equipe, equipe2);
        Partida partida2 = new Partida(equipe3, equipe);
        Partida partida3 = new Partida(equipe2, equipe3);

        // CRIANDO LISTA DAS PARTIDAS
        List<Partida> partidas = new ArrayList<>();

        // ADICIONANDO AS PARTIDAS A LISTA
        partidas.add(partida1);
        partidas.add(partida2);
        partidas.add(partida3);

        partida1.registrarResultado(2, 1);
        partida2.registrarResultado(0, 3);
        partida3.registrarResultado(1, 1);

        // GERACAO DA LISTA DE ESTATISTICAS DAS PARTIDAS CONFORME AS PONTUACOES

        ClassificacaoService classificacaoService = new ClassificacaoService();
        List<EstatisticaEquipe> classificacao =
                classificacaoService.gerarEstatisticas(campeonato, partidas);

        // EXIBINDO A CLASSIFICACAO DAS EQUIPES

        for (EstatisticaEquipe estatistica : classificacao) {
            System.out.println(estatistica.getEquipe().getNomeEquipe() + " - " + "Pontos: " + estatistica.getPontos()
                    + " - " + "Saldo: " + estatistica.getSaldoGols() + " - " + " Vitorias: " + estatistica.getVitorias() +
                    " - " + "Empates: " + estatistica.getEmpates() + " - " + "Derrotas: " + estatistica.getDerrotas()
                    + " - " + "Gols Marcados: " + estatistica.getGolsMarcados() + " - " + "Gols Sofridos: " + estatistica.getGolsSofridos());
        }


    }
}
