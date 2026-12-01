package br.edu.clinica.state;

import br.edu.clinica.model.Consulta;

/**
 * PADRÃO STATE — estado concreto "CANCELADA" (estado final).
 * Responsável: Marcela Lima
 *
 * Nenhuma transição é permitida: uma consulta cancelada não pode
 * ser atendida nem cancelada novamente.
 */
public class EstadoCancelada implements EstadoConsulta {

    @Override
    public void avancar(Consulta consulta) {
        throw new TransicaoInvalidaException(getNome(), "avançar");
    }

    @Override
    public void cancelar(Consulta consulta) {
        throw new TransicaoInvalidaException(getNome(), "cancelar");
    }

    @Override
    public String getNome() {
        return "CANCELADA";
    }

    @Override
    public boolean isFinal() {
        return true;
    }
}
