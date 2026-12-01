package br.edu.clinica.template;

import br.edu.clinica.model.Consulta;
import br.edu.clinica.model.Medico;
import br.edu.clinica.model.Paciente;
import br.edu.clinica.model.Prescricao;

import java.time.LocalDateTime;
import java.util.List;

import static br.edu.clinica.util.MiniTeste.*;

/**
 * Testes do PADRÃO TEMPLATE METHOD.
 * Padrão atribuído a: Pedro Rosa | Implementação: Marcela Lima
 */
public class RelatorioTemplateTest {

    private static List<String> linhas(String texto) {
        return List.of(texto.split("\\R"));
    }

    public static void main(String[] args) {
        Paciente paciente = new Paciente("Helena", "666");
        Medico medico = new Medico("Carlos", "CRM-1234", "Clínico");
        Consulta consulta = new Consulta(paciente, medico, LocalDateTime.of(2026, 12, 10, 14, 30));

        teste("Relatório de consulta segue cabeçalho -> corpo -> rodapé", () -> {
            List<String> l = linhas(new RelatorioConsulta(consulta).gerar());
            iguais("==== MediClinic | Relatório de Consulta ====", l.get(0));
            iguais("Paciente: Helena (666)", l.get(1));
            iguais("Data/hora: 10/12/2026 14:30", l.get(3));
            iguais("Situação: AGENDADA", l.get(4));
            verdadeiro(l.get(l.size() - 1).startsWith("---- Documento gerado"), "última linha deve ser o rodapé");
        });

        teste("Hook: relatório de consulta não tem assinatura", () ->
                verdadeiro(!new RelatorioConsulta(consulta).gerar().contains("Assinatura"), "não deveria ter assinatura"));

        teste("Hook: receita tem assinatura logo antes do rodapé", () -> {
            List<String> l = linhas(new RelatorioPrescricao(paciente, medico, new Prescricao("1cp 8/8h por 5d")).gerar());
            iguais("==== MediClinic | Receita / Prescrição ====", l.get(0));
            iguais("Uso: 1cp 8/8h por 5d", l.get(3));
            verdadeiro(l.get(l.size() - 2).startsWith("Assinatura"), "penúltima linha deve ser a assinatura");
        });

        teste("Relatório reflete o estado atual da consulta", () -> {
            Consulta c = new Consulta(paciente, medico, LocalDateTime.of(2026, 12, 10, 14, 30));
            c.avancar();
            verdadeiro(new RelatorioConsulta(c).gerar().contains("Situação: EM_ATENDIMENTO"), "deveria mostrar EM_ATENDIMENTO");
        });

        teste("Um novo tipo de relatório só implementa título e corpo; a estrutura vem pronta", () -> {
            RelatorioTemplate atestado = new RelatorioTemplate() {
                @Override protected String titulo() { return "Atestado"; }
                @Override protected void corpo(List<String> linhas) { linhas.add("Afastamento de 2 dias"); }
            };
            List<String> l = linhas(atestado.gerar());
            iguais(4, l.size()); // cabeçalho, corpo, assinatura, rodapé
            iguais("==== MediClinic | Atestado ====", l.get(0));
        });

        finalizar();
    }
}
