package br.edu.clinica.interpreter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * PADRÃO INTERPRETER — TerminalExpression do intervalo.
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 *
 * Reconhece "8/8h", "12/12h", "6/6h". O intervalo precisa dividir 24h.
 */
public class IntervaloExpressao implements Expressao {

    private static final Pattern FORMATO = Pattern.compile("(\\d+)/(\\d+)h");
    private final String token;

    public IntervaloExpressao(String token) { this.token = token; }

    @Override
    public void interpretar(ContextoPrescricao contexto) {
        Matcher m = FORMATO.matcher(token);
        if (!m.matches() || !m.group(1).equals(m.group(2)))
            throw new PrescricaoInvalidaException("Intervalo inválido: '" + token + "' (use ex.: 8/8h)");
        int horas = Integer.parseInt(m.group(1));
        if (horas <= 0 || 24 % horas != 0)
            throw new PrescricaoInvalidaException("O intervalo deve dividir 24h: '" + token + "'");
        contexto.setIntervaloHoras(horas);
    }
}
