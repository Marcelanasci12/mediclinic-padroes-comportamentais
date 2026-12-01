package br.edu.clinica.strategy;

import br.edu.clinica.model.Paciente;

/**
 * PADRÃO STRATEGY — estratégia concreta: emergência.
 * Padrão atribuído a: Raul Crespo | Implementação: Marcela Lima
 */
public class AtendimentoEmergencia implements EstrategiaAtendimento {

    @Override
    public String atender(Paciente paciente) {
        return paciente.getNome() + " atendido(a) imediatamente, sem agendamento, com equipe de plantão";
    }

    @Override
    public String getNome() { return "Emergência"; }

    @Override
    public int tempoMaximoEsperaMinutos() { return 0; }
}
