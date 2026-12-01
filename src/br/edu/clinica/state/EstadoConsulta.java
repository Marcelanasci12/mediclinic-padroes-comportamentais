package br.edu.clinica.state;

import br.edu.clinica.model.Consulta;

/**
 * PADRÃO STATE — interface "State".
 * Responsável: Marcela Lima
 *
 * Cada estado do ciclo de vida da consulta implementa esta interface e
 * decide sozinho quais transições são permitidas a partir dele.
 * A Consulta (Context) apenas delega para o estado atual.
 */
public interface EstadoConsulta {

    /** Avança a consulta para o próximo estado do fluxo normal. */
    void avancar(Consulta consulta);

    /** Cancela a consulta, se o estado atual permitir. */
    void cancelar(Consulta consulta);

    /** Nome do estado, usado em logs e no toString da Consulta. */
    String getNome();

    /** Indica se o estado é final (não aceita mais nenhuma transição). */
    default boolean isFinal() {
        return false;
    }
}
