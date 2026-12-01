package br.edu.clinica.state;

/**
 * PADRÃO STATE — exceção lançada quando um estado recusa uma transição.
 * Responsável: Marcela Lima
 */
public class TransicaoInvalidaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public TransicaoInvalidaException(String estadoAtual, String acao) {
        super("Transição inválida: não é possível " + acao
                + " uma consulta no estado " + estadoAtual + ".");
    }
}
