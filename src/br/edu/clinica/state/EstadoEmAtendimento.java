package br.edu.clinica.state;

import br.edu.clinica.model.Consulta;

/**
 * PADRÃO STATE — estado concreto "EM_ATENDIMENTO".
 * Responsável: Marcela Lima
 *
 * Transições permitidas:
 *   avancar  -> CONCLUIDA
 *   cancelar -> NÃO permitido: o atendimento já começou e precisa ser
 *               finalizado (regra de negócio adotada neste projeto).
 */
public class EstadoEmAtendimento implements EstadoConsulta {

    @Override
    public void avancar(Consulta consulta) {
        consulta.alterarEstado(new EstadoConcluida());
    }

    @Override
    public void cancelar(Consulta consulta) {
        throw new TransicaoInvalidaException(getNome(), "cancelar");
    }

    @Override
    public String getNome() {
        return "EM_ATENDIMENTO";
    }
}
