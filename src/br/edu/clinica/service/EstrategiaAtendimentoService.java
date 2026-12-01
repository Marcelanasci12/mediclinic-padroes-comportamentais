package br.edu.clinica.service;

import br.edu.clinica.model.Paciente;
import br.edu.clinica.strategy.AtendimentoPresencial;
import br.edu.clinica.strategy.EstrategiaAtendimento;

/**
 * PADRÃO STRATEGY — Context.
 * Padrão atribuído a: Raul Crespo | Implementação: Marcela Lima
 *
 * Antes havia um método por modalidade (atenderPresencial, atenderTelemedicina,
 * atenderEmergencia). Agora o service guarda uma estratégia e delega a ela;
 * a modalidade pode ser trocada em tempo de execução com setEstrategia().
 */
public class EstrategiaAtendimentoService {

    private EstrategiaAtendimento estrategia;

    public EstrategiaAtendimentoService() {
        this(new AtendimentoPresencial()); // modalidade padrão
    }

    public EstrategiaAtendimentoService(EstrategiaAtendimento estrategia) {
        this.estrategia = validar(estrategia);
    }

    public void setEstrategia(EstrategiaAtendimento estrategia) {
        this.estrategia = validar(estrategia);
    }

    private static EstrategiaAtendimento validar(EstrategiaAtendimento estrategia) {
        if (estrategia == null)
            throw new IllegalArgumentException("A estratégia de atendimento não pode ser nula");
        return estrategia;
    }

    public EstrategiaAtendimento getEstrategia() { return estrategia; }

    public String atender(Paciente p) {
        String resultado = estrategia.atender(p);
        System.out.println("[Service] " + estrategia.getNome()
                + " (espera máx. " + estrategia.tempoMaximoEsperaMinutos() + " min): " + resultado);
        return resultado;
    }
}
