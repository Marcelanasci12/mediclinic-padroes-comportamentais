package br.edu.clinica.interpreter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * PADRÃO INTERPRETER — TerminalExpression da duração.
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 *
 * Reconhece "por 5d" (recebe o par de tokens "por" e "5d").
 */
public class DuracaoExpressao implements Expressao {

    private static final Pattern FORMATO = Pattern.compile("(\\d+)d");
    private final String palavra;
    private final String valor;

    public DuracaoExpressao(String palavra, String valor) { this.palavra = palavra; this.valor = valor; }

    @Override
    public void interpretar(ContextoPrescricao contexto) {
        Matcher m = valor == null ? null : FORMATO.matcher(valor);
        if (!"por".equals(palavra) || m == null || !m.matches())
            throw new PrescricaoInvalidaException("Duração inválida: '" + palavra + " " + valor + "' (use ex.: por 5d)");
        int dias = Integer.parseInt(m.group(1));
        if (dias <= 0)
            throw new PrescricaoInvalidaException("A duração deve ser maior que zero");
        contexto.setDias(dias);
    }
}
