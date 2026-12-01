package br.edu.clinica.chain;

/**
 * PADRÃO CHAIN OF RESPONSIBILITY — elo de clínico geral (último da cadeia).
 * Padrão atribuído a: Ana Licia | Implementação: Marcela Lima
 *
 * Recebe todos os casos que os elos anteriores não trataram.
 */
public class ClinicoGeralHandler extends EncaminhamentoHandler {

    @Override
    protected boolean podeTratar(SolicitacaoEncaminhamento s) {
        return true;
    }

    @Override
    protected String tratar(SolicitacaoEncaminhamento s) {
        return "Clínico geral";
    }
}
