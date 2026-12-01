package br.edu.clinica.controller;

import br.edu.clinica.model.Consulta;
import br.edu.clinica.model.Medico;
import br.edu.clinica.model.Paciente;
import br.edu.clinica.model.Prescricao;
import br.edu.clinica.model.RegistroClinico;
import br.edu.clinica.model.RegistroConsulta;
import br.edu.clinica.model.RegistroPrescricao;
import br.edu.clinica.service.RelatorioService;
import br.edu.clinica.service.VisitaService;
import br.edu.clinica.view.ConsoleView;

import java.time.LocalDateTime;
import java.util.List;

public class RelatorioController {
    private final ConsoleView view = new ConsoleView();
    private final RelatorioService relatorioService = new RelatorioService();
    private final VisitaService visitaService = new VisitaService();

    public void gerarRelatorio(){
        // PADRÃO TEMPLATE METHOD — Padrão atribuído a: Pedro Rosa | Implementação: Marcela Lima
        view.titulo("Template Method — Relatórios");
        var paciente = new Paciente("Helena", "666");
        var medico = new Medico("Carlos", "CRM-1234", "Clínico");
        relatorioService.gerarRelatorioConsulta(
                new Consulta(paciente, medico, LocalDateTime.of(2026, 12, 10, 14, 30)));
        System.out.println();
        relatorioService.gerarRelatorioPrescricao(paciente, medico, new Prescricao("1cp 8/8h por 5d"));
        view.linha();
    }

    public void executarVisitante(){
        view.titulo("Visitor — Operação sobre registros diversos");
        List<RegistroClinico> registros = List.of(
                new RegistroConsulta("c-001"),
                new RegistroPrescricao("p-010"),
                new RegistroConsulta("c-002")
        );
        visitaService.visitarRegistros(registros);
        view.linha();
    }
}
