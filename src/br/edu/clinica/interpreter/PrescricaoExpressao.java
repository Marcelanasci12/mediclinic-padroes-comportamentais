package br.edu.clinica.interpreter;

import java.util.List;

/**
 * PADRÃO INTERPRETER — NonterminalExpression (regra "prescricao").
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 *
 * Interpreta a prescrição completa delegando às expressões filhas, em ordem.
 */
public class PrescricaoExpressao implements Expressao {

    private final List<Expressao> partes;

    public PrescricaoExpressao(Expressao dose, Expressao intervalo, Expressao duracao) {
        this.partes = List.of(dose, intervalo, duracao);
    }

    @Override
    public void interpretar(ContextoPrescricao contexto) {
        for (Expressao parte : partes) {
            parte.interpretar(contexto);
        }
    }
}
