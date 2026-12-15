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
            if (!partida.isFinalizada()) {
                continue;
            }
            Equipe equipeCasa = partida.getEquipeCasa();
            Equipe equipeVisitante = partida.getEquipeVisitante();
            for (EstatisticaEquipe estatistica : estatisticas) {
                // VERIFICAÇÃO DA CASA
                if (estatistica.getEquipe() == equipeCasa) {
                    if (partida.getGolsCasa() > partida.getGolsVisitante()) {
                        estatistica.registrarVitoria();
                    } else if (partida.getGolsCasa() < partida.getGolsVisitante()) {
                        estatistica.registrarDerrota();
                    } else if (partida.getGolsCasa() == partida.getGolsVisitante()) {
                        estatistica.registrarEmpate();
                    }
                } //VERIFICAÇÃO DO VISITANTE
                else if (estatistica.getEquipe() == equipeVisitante) {
                    if (partida.getGolsVisitante() > partida.getGolsCasa()) {
                        estatistica.registrarVitoria();
                    } else if (partida.getGolsVisitante() < partida.getGolsCasa()) {
                        estatistica.registrarDerrota();
                    } else if (partida.getGolsVisitante() == partida.getGolsCasa()) {
                        estatistica.registrarEmpate();
                    }
                }


            }
        }
        return estatisticas;

    }
}