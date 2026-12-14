package Serviços;

import Enumerações.Modalidade;
import Modelos.Campeonato;
import Modelos.Equipe;

public class Main {
    static void main() {

       Equipe equipe = new Equipe("RedWolf");
       Equipe equipe2 = new Equipe("BlackPanters");
       Equipe equipe3 = new Equipe("TigerOfDestruction");

       Campeonato campeonato = new Campeonato("COPA ARENA", Modalidade.FUTBOL);
       campeonato.adicionarEquipe(equipe);
       campeonato.adicionarEquipe(equipe2);
       campeonato.adicionarEquipe(equipe3);

        System.out.println("=== Campeonato ===");
        System.out.println("Nome do campeonato: " + campeonato.getNome());
        System.out.println("Modalidade: " + campeonato.getModalidade());
        System.out.println("Equipes participantes:");
       for( Equipe equipes : campeonato.getEquipes()){
           System.out.println("-" + equipes.getNomeEquipe());
       }

    }
}
