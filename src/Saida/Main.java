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
        List<Partida> partidas = new ArrayList<>();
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
                    System.out.println("Registrar partida");

                    if (campeonatos.isEmpty()) {
                        System.out.println("Cadastre um campeonato antes!");
                        break;
                    }

                    // Exibir campeonatos disponíveis
                    for (int i = 0; i < campeonatos.size(); i++) {
                        System.out.println(i + " - " + campeonatos.get(i).getNome());
                    }

                    System.out.println("Escolha o índice do campeonato:");
                    int indice = sc.nextInt();

                    if (indice < 0 || indice >= campeonatos.size()) {
                        System.out.println("Índice inválido! Tente novamente.");
                    } else {
                        Campeonato campeonatoSelecionado = campeonatos.get(indice);

                        // Exibir equipes do campeonato
                        for (int i = 0; i < campeonatoSelecionado.getEquipes().size(); i++) {
                            System.out.println(i + " - " +
                                    campeonatoSelecionado.getEquipes().get(i).getNomeEquipe());
                        }

                        // Escolher equipe da casa
                        System.out.println("Escolha o índice da equipe da casa:");
                        int indiceCasa = sc.nextInt();

                        if (indiceCasa < 0 || indiceCasa >= campeonatoSelecionado.getEquipes().size()) {
                            System.out.println("Índice inválido!");
                        } else {
                            Equipe equipeCasa = campeonatoSelecionado.getEquipes().get(indiceCasa);

                            // Escolher equipe visitante
                            System.out.println("Escolha o índice da equipe visitante:");
                            int indiceVisitante = sc.nextInt();

                            if (indiceVisitante < 0 || indiceVisitante >= campeonatoSelecionado.getEquipes().size()) {
                                System.out.println("Índice inválido!");
                            } else {
                                Equipe equipeVisitante = campeonatoSelecionado.getEquipes().get(indiceVisitante);

                                if (equipeVisitante == equipeCasa) {
                                    System.out.println("Uma equipe não pode jogar contra ela mesma!");
                                } else {
                                    Partida partida = new Partida(equipeCasa, equipeVisitante);
                                    partidas.add(partida);
                                    System.out.println("Equipes selecionadas corretamente!");
                                }
                            }
                        }
                    }
                    break;

                case 4:
                    System.out.println("Registar resultado");
                    if (partidas.isEmpty()) {
                        System.out.println("Nenhuma partida registada!");
                    } else {
                        for (int i = 0; i < partidas.size(); i++) {
                            System.out.println(i + " - " + partidas.get(i).getEquipeCasa().getNomeEquipe() + " - " + partidas.get(i).getEquipeVisitante().getNomeEquipe());
                        }
                        System.out.println("Qual partida deseja selecionar?");
                        System.out.println("Coloque o indice:");
                        int indicePartida = sc.nextInt();
                        if (indicePartida < 0 || indicePartida >= partidas.size()) {
                            System.out.println("Indice invalido!");
                        } else {
                            Partida partidaSelecionada = partidas.get(indicePartida);
                            System.out.println("Quantos gols a Equipe da casa fez?");
                            int golsCasa = sc.nextInt();
                            System.out.println("Quantos gols a Equipe visitante fez?");
                            int golsVisitante = sc.nextInt();
                            partidaSelecionada.registrarResultado(golsCasa, golsVisitante);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Exibir classificação");
                    break;

                default:
                    System.out.println("Opção invalida!");

            }
            opcao = menu.exibirMenu();
        }

    }
}