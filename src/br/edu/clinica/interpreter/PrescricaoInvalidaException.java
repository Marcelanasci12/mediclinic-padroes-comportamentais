package br.edu.clinica.interpreter;

/**
 * PADRÃO INTERPRETER — erro de sintaxe na prescrição.
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 */
public class PrescricaoInvalidaException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public PrescricaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
