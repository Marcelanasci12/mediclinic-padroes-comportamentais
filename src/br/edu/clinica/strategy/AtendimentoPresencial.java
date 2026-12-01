package br.edu.clinica.strategy;

import br.edu.clinica.model.Paciente;

/**
 * PADRÃO STRATEGY — estratégia concreta: atendimento presencial.
 * Padrão atribuído a: Raul Crespo | Implementação: Marcela Lima
 */
public class AtendimentoPresencial implements EstrategiaAtendimento {

    @Override
    public String atender(Paciente paciente) {
        return "Check-in de " + paciente.getNome() + " na recepção, sala de espera e consulta no consultório";
    }

    @Override
    public String getNome() { return "Presencial"; }

    @Override
    public int tempoMaximoEsperaMinutos() { return 30; }
}
