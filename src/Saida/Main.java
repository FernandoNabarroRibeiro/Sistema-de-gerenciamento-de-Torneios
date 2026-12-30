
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

        // ASSOCIAÇÃO COM A CLASSE MENU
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

                    for (int i = 0; i < campeonatos.size(); i++) {
                        System.out.println(i + " - " + campeonatos.get(i).getNome());
                    }

                    System.out.println("Escolha o índice do campeonato:");
                    int indice = sc.nextInt();

                    if (indice < 0 || indice >= campeonatos.size()) {
                        System.out.println("Índice inválido! Tente novamente.");
                    } else {

                        Campeonato campeonatoSelecionado = campeonatos.get(indice);

                        if (campeonatoSelecionado.getEquipes().size() < 2) {
                            System.out.println("O campeonato precisa ter pelo menos duas equipes!");
                            break;
                        }

                        for (int i = 0; i < campeonatoSelecionado.getEquipes().size(); i++) {
                            System.out.println(i + " - " +
                                    campeonatoSelecionado.getEquipes().get(i).getNomeEquipe());
                        }

                        System.out.println("Escolha o índice da equipe da casa:");
                        int indiceCasa = sc.nextInt();

                        if (indiceCasa < 0 || indiceCasa >= campeonatoSelecionado.getEquipes().size()) {
                            System.out.println("Índice inválido!");
                        } else {

                            Equipe equipeCasa = campeonatoSelecionado.getEquipes().get(indiceCasa);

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

                                    campeonatoSelecionado.adicionarPartida(partida);
                                    partidas.add(partida);

                                    System.out.println("Partida registrada no campeonato com sucesso!");
                                }
                            }
                        }
                    }

                    break;


                case 4:
                    System.out.println("Registrar resultado");

                    if (campeonatos.isEmpty()) {
                        System.out.println("Nenhum campeonato registado!");
                        break;
                    }

                    // Exibir campeonatos
                    for (int i = 0; i < campeonatos.size(); i++) {
                        System.out.println(i + " - " + campeonatos.get(i).getNome());
                    }

                    System.out.println("Escolha o campeonato:");
                    int indiceCampeonatoResultado = sc.nextInt();

                    if (indiceCampeonatoResultado < 0 ||
                            indiceCampeonatoResultado >= campeonatos.size()) {

                        System.out.println("Indice invalido!");

                    } else {

                        Campeonato campeonatoSelecionado = campeonatos.get(indiceCampeonatoResultado);

                        List<Partida> partidasCampeonato = campeonatoSelecionado.getPartidas();

                        if (partidasCampeonato.isEmpty()) {
                            System.out.println("Nenhuma partida registrada neste campeonato!");
                            break;
                        }

                        // Exibir partidas do campeonato
                        for (int i = 0; i < partidasCampeonato.size(); i++) {

                            Partida partida = partidasCampeonato.get(i);

                            System.out.println(i + " - " +
                                    partida.getEquipeCasa().getNomeEquipe() + " x " +
                                    partida.getEquipeVisitante().getNomeEquipe());
                        }

                        System.out.println("Escolha a partida:");
                        int indicePartida = sc.nextInt();

                        if (indicePartida < 0 || indicePartida >= partidasCampeonato.size()) {

                            System.out.println("Indice invalido!");

                        } else {

                            Partida partidaSelecionada = partidasCampeonato.get(indicePartida);

                            System.out.println("Quantos gols a equipe da casa fez?");
                            int golsCasa = sc.nextInt();

                            System.out.println("Quantos gols a equipe visitante fez?");
                            int golsVisitante = sc.nextInt();

                            partidaSelecionada.registrarResultado(golsCasa, golsVisitante);

                            System.out.println("Resultado registrado com sucesso!");
                        }
                    }

                    break;


                case 5:
                    System.out.println("Exibir classificação");

                    if (campeonatos.isEmpty()) {
                        System.out.println("Nenhum campeonato registado!");
                    } else {

                        for (int i = 0; i < campeonatos.size(); i++) {
                            System.out.println(i + " - " + campeonatos.get(i).getNome());
                        }

                        System.out.println("Qual campeonato deseja selecionar?");
                        System.out.println("Coloque o indice:");

                        int indiceCampeonato = sc.nextInt();

                        if (indiceCampeonato < 0 || indiceCampeonato >= campeonatos.size()) {
                            System.out.println("Indice invalido!");
                        } else {

                            Campeonato campeonatoSelecionado = campeonatos.get(indiceCampeonato);

                            ClassificacaoService classificacaoService = new ClassificacaoService();

                            List<EstatisticaEquipe> classificacao =
                                    classificacaoService.gerarEstatisticas(
                                            campeonatoSelecionado,
                                            campeonatoSelecionado.getPartidas()
                                    );

                            for (EstatisticaEquipe estatistica : classificacao) {

                                System.out.println(
                                        estatistica.getEquipe().getNomeEquipe() +
                                                " - Pontos: " + estatistica.getPontos() +
                                                " - Saldo: " + estatistica.getSaldoGols() +
                                                " - Vitorias: " + estatistica.getVitorias() +
                                                " - Empates: " + estatistica.getEmpates() +
                                                " - Derrotas: " + estatistica.getDerrotas() +
                                                " - Gols Marcados: " + estatistica.getGolsMarcados() +
                                                " - Gols Sofridos: " + estatistica.getGolsSofridos()
                                );
                            }
                        }
                    }

                    break;

                default:
                    System.out.println("Opção invalida!");
            }

            opcao = menu.exibirMenu();
        }
    }
}
