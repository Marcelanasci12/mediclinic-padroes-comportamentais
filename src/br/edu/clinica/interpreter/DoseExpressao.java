package br.edu.clinica.interpreter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * PADRÃO INTERPRETER — TerminalExpression da dose.
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 *
 * Reconhece "1cp", "10ml", "20gts" (cp = comprimido, ml = mililitro, gts = gotas).
 */
public class DoseExpressao implements Expressao {

    private static final Pattern FORMATO = Pattern.compile("(\\d+)(cp|ml|gts)");
    private final String token;

    public DoseExpressao(String token) { this.token = token; }

    @Override
    public void interpretar(ContextoPrescricao contexto) {
        Matcher m = FORMATO.matcher(token);
        if (!m.matches())
            throw new PrescricaoInvalidaException("Dose inválida: '" + token + "' (use ex.: 1cp, 10ml, 20gts)");
        int quantidade = Integer.parseInt(m.group(1));
        if (quantidade <= 0)
            throw new PrescricaoInvalidaException("A dose deve ser maior que zero: '" + token + "'");
        contexto.setDose(quantidade, m.group(2));
    }
}
