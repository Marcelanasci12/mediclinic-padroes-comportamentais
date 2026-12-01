package br.edu.clinica.interpreter;

/**
 * PADRÃO INTERPRETER — AbstractExpression.
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 *
 * Gramática interpretada (texto padronizado de prescrição):
 *   prescricao := dose intervalo duracao
 *   dose       := NUMERO UNIDADE            ex.: 1cp, 10ml, 20gts
 *   intervalo  := NUMERO "/" NUMERO "h"     ex.: 8/8h
 *   duracao    := "por" NUMERO "d"          ex.: por 5d
 */
public interface Expressao {
    void interpretar(ContextoPrescricao contexto);
}
