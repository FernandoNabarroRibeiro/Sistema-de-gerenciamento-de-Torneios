package Serviços;

import Enumerações.Modalidade;
import Modelos.Campeonato;
import Modelos.Equipe;
import Modelos.Partida;

public class Main {
    static void main() {

        Equipe equipe = new Equipe("RedWolf");
        Equipe equipe2 = new Equipe("BlackPanters");
        Equipe equipe3 = new Equipe("Dragons");


        Partida partida = new Partida(equipe, equipe2);
        partida.registrarResultado(2, 1);

        System.out.println("--- PARTIDA --- ");
        System.out.println(partida.getEquipeCasa().getNomeEquipe() + " " + partida.getGolsCasa()
                + " X " + partida.getGolsVisitante() + " " + partida.getEquipeVisitante().getNomeEquipe());
        System.out.println("Status: " + (partida.isFinalizada() ? "Finalizada" : "Em andamento"));
    }
}
