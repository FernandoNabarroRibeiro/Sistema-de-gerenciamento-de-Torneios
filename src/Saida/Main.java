package Saida;

import Modelos.EstatisticaEquipe;
import Modelos.Partida;
import Enumerações.Modalidade;
import Modelos.Campeonato;
import Modelos.Equipe;
import Serviços.ClassificacaoService;

import java.util.List;
import java.util.ArrayList;


public class Main {
    static void main() {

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
