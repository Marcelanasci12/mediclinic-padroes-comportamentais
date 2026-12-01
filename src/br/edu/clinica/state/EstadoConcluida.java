package br.edu.clinica.state;

import br.edu.clinica.model.Consulta;

/**
 * PADRÃO STATE — estado concreto "CONCLUIDA" (estado final).
 * Responsável: Marcela Lima
 *
 * Nenhuma transição é permitida: uma consulta concluída não pode
 * avançar nem ser cancelada.
 */
public class EstadoConcluida implements EstadoConsulta {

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
        return "CONCLUIDA";
    }

    @Override
    public boolean isFinal() {
        return true;
    }
}
