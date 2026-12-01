package br.edu.clinica.service;

import br.edu.clinica.interpreter.ContextoPrescricao;
import br.edu.clinica.interpreter.ParserPrescricao;
import br.edu.clinica.interpreter.PrescricaoInvalidaException;
import br.edu.clinica.model.Prescricao;

/**
 * PADRÃO INTERPRETER — Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 *
 * Antes só imprimia o texto. Agora usa o ParserPrescricao para montar a árvore
 * de expressões e obter dose, intervalo, duração e total de unidades.
 */
public class PrescricaoService {

    private final ParserPrescricao parser = new ParserPrescricao();

    public ContextoPrescricao interpretar(Prescricao prescricao){
        try {
            ContextoPrescricao resultado = parser.interpretar(prescricao.getTextoPadronizado());
            System.out.println("[Service] \"" + prescricao.getTextoPadronizado() + "\" => " + resultado);
            return resultado;
        } catch (PrescricaoInvalidaException e) {
            System.out.println("[Service] Prescrição rejeitada \"" + prescricao.getTextoPadronizado() + "\": " + e.getMessage());
            return null;
        }
    }
}
