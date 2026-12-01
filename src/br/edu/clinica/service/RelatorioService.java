package br.edu.clinica.service;

import br.edu.clinica.model.Consulta;
import br.edu.clinica.model.Medico;
import br.edu.clinica.model.Paciente;
import br.edu.clinica.model.Prescricao;
import br.edu.clinica.template.RelatorioConsulta;
import br.edu.clinica.template.RelatorioPrescricao;
import br.edu.clinica.template.RelatorioTemplate;

/**
 * PADRÃO TEMPLATE METHOD — Padrão atribuído a: Pedro Rosa | Implementação: Marcela Lima
 *
 * O service não monta mais o texto: escolhe o relatório concreto e chama gerar(),
 * o método-template que garante a mesma estrutura para todos.
 */
public class RelatorioService {

    public String gerar(RelatorioTemplate relatorio){
        String texto = relatorio.gerar();
        System.out.println(texto);
        return texto;
    }

    public String gerarRelatorioConsulta(Consulta consulta){
        return gerar(new RelatorioConsulta(consulta));
    }

    public String gerarRelatorioPrescricao(Paciente paciente, Medico medico, Prescricao prescricao){
        return gerar(new RelatorioPrescricao(paciente, medico, prescricao));
    }
}
