package br.edu.clinica.strategy;

import br.edu.clinica.model.Paciente;

/**
 * PADRÃO STRATEGY — interface Strategy.
 * Padrão atribuído a: Raul Crespo | Implementação: Marcela Lima
 *
 * Cada modalidade de atendimento é um algoritmo intercambiável.
 */
public interface EstrategiaAtendimento {

    /** Executa o atendimento e devolve a descrição do que foi feito. */
    String atender(Paciente paciente);

    /** Nome da modalidade. */
    String getNome();

    /** Tempo máximo de espera previsto, em minutos. */
    int tempoMaximoEsperaMinutos();
}
