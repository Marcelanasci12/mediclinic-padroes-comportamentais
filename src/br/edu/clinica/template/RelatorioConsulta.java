package br.edu.clinica.template;

import br.edu.clinica.model.Consulta;

import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * PADRÃO TEMPLATE METHOD — relatório concreto de consulta.
 * Padrão atribuído a: Pedro Rosa | Implementação: Marcela Lima
 *
 * Relatório interno de agenda: não exige assinatura (usa o hook).
 */
public class RelatorioConsulta extends RelatorioTemplate {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private final Consulta consulta;

    public RelatorioConsulta(Consulta consulta) { this.consulta = consulta; }

    @Override
    protected String titulo() { return "Relatório de Consulta"; }

    @Override
    protected void corpo(List<String> linhas) {
        linhas.add("Paciente: " + consulta.getPaciente());
        linhas.add("Médico(a): " + consulta.getMedico());
        linhas.add("Data/hora: " + consulta.getDataHora().format(FORMATO));
        linhas.add("Situação: " + consulta.getNomeEstado());
    }

    @Override
    protected boolean incluirAssinatura() { return false; }
}
