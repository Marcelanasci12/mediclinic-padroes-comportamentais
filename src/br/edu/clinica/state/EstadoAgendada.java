package br.edu.clinica.state;

import br.edu.clinica.model.Consulta;

/**
 * PADRÃO STATE — estado concreto "AGENDADA" (estado inicial).
 * Responsável: Marcela Lima
 *
 * Transições permitidas:
 *   avancar  -> EM_ATENDIMENTO (paciente chamado pelo médico)
 *   cancelar -> CANCELADA      (desistência antes do atendimento)
 */
public class EstadoAgendada implements EstadoConsulta {

    @Override
    public void avancar(Consulta consulta) {
        consulta.alterarEstado(new EstadoEmAtendimento());
    }

    @Override
    public void cancelar(Consulta consulta) {
        consulta.alterarEstado(new EstadoCancelada());
    }

    @Override
    public String getNome() {
        return "AGENDADA";
    }
}
