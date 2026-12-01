package br.edu.clinica.template;

import br.edu.clinica.model.Medico;
import br.edu.clinica.model.Paciente;
import br.edu.clinica.model.Prescricao;

import java.util.List;

/**
 * PADRÃO TEMPLATE METHOD — relatório concreto de prescrição (receita).
 * Padrão atribuído a: Pedro Rosa | Implementação: Marcela Lima
 *
 * Receita precisa da assinatura do médico, então mantém o hook padrão.
 */
public class RelatorioPrescricao extends RelatorioTemplate {

    private final Paciente paciente;
    private final Medico medico;
    private final Prescricao prescricao;

    public RelatorioPrescricao(Paciente paciente, Medico medico, Prescricao prescricao) {
        this.paciente = paciente; this.medico = medico; this.prescricao = prescricao;
    }

    @Override
    protected String titulo() { return "Receita / Prescrição"; }

    @Override
    protected void corpo(List<String> linhas) {
        linhas.add("Paciente: " + paciente);
        linhas.add("Prescrito por: " + medico + " (" + medico.getCrm() + ")");
        linhas.add("Uso: " + prescricao.getTextoPadronizado());
    }
}
