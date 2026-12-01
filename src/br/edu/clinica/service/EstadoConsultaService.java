package br.edu.clinica.service;

import br.edu.clinica.model.Consulta;
import br.edu.clinica.state.TransicaoInvalidaException;

/**
 * PADRÃO STATE — Responsável: Marcela Lima
 *
 * Antes: este service decidia as transições com um switch sobre Strings.
 * Agora: ele apenas pede à Consulta (Context) que avance/cancele; quem decide
 * se a transição é válida é o objeto de estado atual (pacote br.edu.clinica.state).
 */
public class EstadoConsultaService {

    public void avancar(Consulta c){
        executar(c, "avançar", c::avancar);
    }

    public void cancelar(Consulta c){
        executar(c, "cancelar", c::cancelar);
    }

    private void executar(Consulta c, String acao, Runnable transicao){
        String anterior = c.getNomeEstado();
        try {
            transicao.run();
            System.out.println("[Service] Estado: " + anterior + " => " + c.getNomeEstado());
        } catch (TransicaoInvalidaException e) {
            System.out.println("[Service] BLOQUEADO ao " + acao + ": " + e.getMessage());
        }
    }
}
