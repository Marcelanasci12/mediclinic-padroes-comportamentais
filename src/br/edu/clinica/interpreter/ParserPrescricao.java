package br.edu.clinica.interpreter;

/**
 * PADRÃO INTERPRETER — monta a árvore de expressões a partir do texto.
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 *
 * "1cp 8/8h por 5d"  =>  PrescricaoExpressao(
 *                           DoseExpressao("1cp"),
 *                           IntervaloExpressao("8/8h"),
 *                           DuracaoExpressao("por", "5d"))
 */
public class ParserPrescricao {

    public Expressao parse(String texto) {
        if (texto == null || texto.isBlank())
            throw new PrescricaoInvalidaException("Prescrição vazia");
        String[] tokens = texto.trim().toLowerCase().split("\\s+");
        if (tokens.length != 4)
            throw new PrescricaoInvalidaException("Formato esperado: <dose> <intervalo> por <dias>, ex.: 1cp 8/8h por 5d");
        return new PrescricaoExpressao(
                new DoseExpressao(tokens[0]),
                new IntervaloExpressao(tokens[1]),
                new DuracaoExpressao(tokens[2], tokens[3]));
    }

    /** Atalho: monta a árvore, interpreta e devolve o contexto preenchido. */
    public ContextoPrescricao interpretar(String texto) {
        ContextoPrescricao contexto = new ContextoPrescricao();
        parse(texto).interpretar(contexto);
        return contexto;
    }
}
