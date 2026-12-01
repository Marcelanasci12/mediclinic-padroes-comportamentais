package br.edu.clinica.service;

import br.edu.clinica.chain.ClinicoGeralHandler;
import br.edu.clinica.chain.EmergenciaHandler;
import br.edu.clinica.chain.EncaminhamentoHandler;
import br.edu.clinica.chain.EspecialistaHandler;
import br.edu.clinica.chain.SolicitacaoEncaminhamento;
import br.edu.clinica.model.Paciente;

/**
 * PADRÃO CHAIN OF RESPONSIBILITY — Padrão atribuído a: Ana Licia | Implementação: Marcela Lima
 *
 * Monta a cadeia Emergência -> Especialista -> Clínico geral e envia a
 * solicitação ao primeiro elo. O service não sabe quem vai atender.
 */
public class EncaminhamentoService {

    private final EncaminhamentoHandler cadeia;

    public EncaminhamentoService() {
        this(criarCadeiaPadrao());
    }

    /** Permite configurar outra cadeia (usado nos testes). */
    public EncaminhamentoService(EncaminhamentoHandler cadeia) {
        this.cadeia = cadeia;
    }

    public static EncaminhamentoHandler criarCadeiaPadrao() {
        EncaminhamentoHandler inicio = new EmergenciaHandler();
        inicio.setProximo(new EspecialistaHandler())
              .setProximo(new ClinicoGeralHandler());
        return inicio;
    }

    public String encaminhar(SolicitacaoEncaminhamento s) {
        String destino = cadeia.encaminhar(s);
        System.out.println("[Service] " + s.getPaciente().getNome()
                + " (urgência " + s.getUrgencia() + ") encaminhado para: " + destino);
        return destino;
    }

    /** Mantido por compatibilidade: sem dados de triagem, trata como caso não urgente. */
    public String encaminhar(Paciente p) {
        return encaminhar(new SolicitacaoEncaminhamento(p, 1, null));
    }
}
