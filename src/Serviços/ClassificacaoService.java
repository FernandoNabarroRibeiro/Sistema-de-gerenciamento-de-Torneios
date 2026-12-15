package Serviços;

import Modelos.Campeonato;
import Modelos.Equipe;
import Modelos.EstatisticaEquipe;
import Modelos.Partida;
import java.util.List;
import java.util.ArrayList;

public class ClassificacaoService {

    public List<EstatisticaEquipe> gerarEstatisticas(Campeonato campeonato, List<Partida> partidas) {
        List<EstatisticaEquipe> estatisticas = new ArrayList<>();
        for (Equipe equipe : campeonato.getEquipes()) {
            EstatisticaEquipe estatistica = new EstatisticaEquipe(equipe);
            estatisticas.add(estatistica);
        }
        for (Partida partida : partidas) {
            if (!partida.isFinalizada()){
                continue;
            }
            Equipe equipeCasa = partida.getEquipeCasa();
            Equipe equipeVisitante = partida.getEquipeVisitante();
            for (EstatisticaEquipe estatistica : estatisticas) {
                if (estatistica.getEquipe() == equipeCasa) {

                }
            }
        }
        return estatisticas;

    }
}