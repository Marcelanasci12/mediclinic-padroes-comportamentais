package br.edu.clinica.strategy;

import br.edu.clinica.model.Paciente;

/**
 * PADRÃO STRATEGY — estratégia concreta: telemedicina.
 * Padrão atribuído a: Raul Crespo | Implementação: Marcela Lima
 */
public class AtendimentoTelemedicina implements EstrategiaAtendimento {

    @Override
    public String atender(Paciente paciente) {
        return "Link de videochamada enviado para " + paciente.getNome() + "; receita emitida em formato digital";
    }

    @Override
    public String getNome() { return "Telemedicina"; }

    @Override
    public int tempoMaximoEsperaMinutos() { return 15; }
}
