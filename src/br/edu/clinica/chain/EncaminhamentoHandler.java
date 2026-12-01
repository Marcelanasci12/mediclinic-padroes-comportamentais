package br.edu.clinica.chain;

/**
 * PADRÃO CHAIN OF RESPONSIBILITY — Handler abstrato.
 * Padrão atribuído a: Ana Licia | Implementação: Marcela Lima
 *
 * Cada elo decide se trata a solicitação (podeTratar) ou a repassa ao próximo.
 * O algoritmo de repasse fica aqui, uma única vez; as subclasses só dizem
 * "quando" tratam e "o que" fazem.
 */
public abstract class EncaminhamentoHandler {

    private EncaminhamentoHandler proximo;

    /** Liga o próximo elo e o devolve, permitindo montar a cadeia encadeando chamadas. */
    public EncaminhamentoHandler setProximo(EncaminhamentoHandler proximo) {
        this.proximo = proximo;
        return proximo;
    }

    /** Retorna o destino do paciente. */
    public final String encaminhar(SolicitacaoEncaminhamento s) {
        if (podeTratar(s)) {
            return tratar(s);
        }
        if (proximo != null) {
            return proximo.encaminhar(s);
        }
        throw new IllegalStateException("Nenhum setor da cadeia aceitou o paciente " + s.getPaciente().getNome());
    }

    protected abstract boolean podeTratar(SolicitacaoEncaminhamento s);

    protected abstract String tratar(SolicitacaoEncaminhamento s);
}
