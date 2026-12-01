package br.edu.clinica.chain;

/**
 * PADRÃO CHAIN OF RESPONSIBILITY — elo de emergência (primeiro da cadeia).
 * Padrão atribuído a: Ana Licia | Implementação: Marcela Lima
 *
 * Urgência 4 ou 5 vai direto para o pronto-socorro, mesmo que precise de especialista.
 */
public class EmergenciaHandler extends EncaminhamentoHandler {

    @Override
    protected boolean podeTratar(SolicitacaoEncaminhamento s) {
        return s.getUrgencia() >= 4;
    }

    @Override
    protected String tratar(SolicitacaoEncaminhamento s) {
        return "Pronto-socorro";
    }
}
