package br.edu.clinica.chain;

/**
 * PADRÃO CHAIN OF RESPONSIBILITY — elo de especialista.
 * Padrão atribuído a: Ana Licia | Implementação: Marcela Lima
 *
 * Casos não urgentes com especialidade indicada pela triagem.
 */
public class EspecialistaHandler extends EncaminhamentoHandler {

    @Override
    protected boolean podeTratar(SolicitacaoEncaminhamento s) {
        return s.precisaDeEspecialista();
    }

    @Override
    protected String tratar(SolicitacaoEncaminhamento s) {
        return "Especialista: " + s.getEspecialidade();
    }
}
