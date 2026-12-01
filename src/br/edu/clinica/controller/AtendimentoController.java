package br.edu.clinica.controller;

import br.edu.clinica.chain.SolicitacaoEncaminhamento;
import br.edu.clinica.model.*;
import br.edu.clinica.service.*;
import br.edu.clinica.strategy.AtendimentoEmergencia;
import br.edu.clinica.strategy.AtendimentoTelemedicina;
import br.edu.clinica.view.ConsoleView;

import java.time.LocalDateTime;

public class AtendimentoController {

    private final ConsoleView view = new ConsoleView();
    private final AtendimentoService atendimentoService = new AtendimentoService();
    private final EncaminhamentoService encaminhamentoService = new EncaminhamentoService();
    private final FilaService filaService = new FilaService();
    private final ProntuarioService prontuarioService = new ProntuarioService();
    private final EstadoConsultaService estadoService = new EstadoConsultaService();
    private final EstrategiaAtendimentoService estrategiaService = new EstrategiaAtendimentoService();

    public void registrarConsulta(){
        view.titulo("Command — Registrar/Alterar/Cancelar");
        var p = new Paciente("Ana", "000.111.222-33");
        var m = new Medico("Carlos", "CRM-1234", "Clínico");
        var c = new Consulta(p, m, LocalDateTime.now().plusDays(1));

        atendimentoService.criarConsulta(c);
        atendimentoService.alterarConsulta(c);
        atendimentoService.cancelarConsulta(c);
        view.linha();
    }

    public void encaminharPaciente(){
        // PADRÃO CHAIN OF RESPONSIBILITY — Padrão atribuído a: Ana Licia | Implementação: Marcela Lima
        view.titulo("Chain of Responsibility — Encaminhamento");
        encaminhamentoService.encaminhar(new SolicitacaoEncaminhamento(new Paciente("Bruno", "111.222.333-44"), 5, null));
        encaminhamentoService.encaminhar(new SolicitacaoEncaminhamento(new Paciente("Carla", "222.333.444-55"), 2, "Cardiologia"));
        encaminhamentoService.encaminhar(new SolicitacaoEncaminhamento(new Paciente("Davi", "333.444.555-66"), 1, null));
        view.linha();
    }

    public void listarPacientesFila(){
        view.titulo("Iterator — Fila de Pacientes");
        filaService.adicionar(new Paciente("Clara","222"));
        filaService.adicionar(new Paciente("Diego","333"));
        filaService.listar();
        view.linha();
    }

    public void historicoProntuario(){
        view.titulo("Memento — Histórico / Desfazer");
        prontuarioService.escrever("Entrada 1: sinais vitais estáveis");
        prontuarioService.escrever("Entrada 2: prescrição adicionada");
        prontuarioService.desfazer(); // restaura Entrada 1 (placeholder)
        view.linha();
    }

    public void fluxoEstadosConsulta(){
        // PADRÃO STATE — Responsável: Marcela Lima
        view.titulo("State — Ciclo de Vida da Consulta");
        var medica = new Medico("Marta","CRM-4321","Pediatra");

        view.info("Cenário 1: fluxo normal e tentativa de cancelar consulta já concluída");
        var c = new Consulta(new Paciente("Eva","444"), medica, LocalDateTime.now().plusHours(3));
        estadoService.avancar(c);   // AGENDADA -> EM_ATENDIMENTO
        estadoService.avancar(c);   // EM_ATENDIMENTO -> CONCLUIDA
        estadoService.cancelar(c);  // bloqueado: CONCLUIDA é estado final

        view.info("Cenário 2: cancelamento antes do atendimento");
        var c2 = new Consulta(new Paciente("Fábio","555"), medica, LocalDateTime.now().plusDays(2));
        estadoService.cancelar(c2); // AGENDADA -> CANCELADA
        estadoService.avancar(c2);  // bloqueado: consulta cancelada não pode ser atendida
        view.linha();
    }

    public void atendimentoComEstrategia(){
        // PADRÃO STRATEGY — Padrão atribuído a: Raul Crespo | Implementação: Marcela Lima
        view.titulo("Strategy — Modos de Atendimento");
        var p = new Paciente("Igor","555");
        estrategiaService.atender(p);                                // padrão: presencial
        estrategiaService.setEstrategia(new AtendimentoTelemedicina());
        estrategiaService.atender(p);
        estrategiaService.setEstrategia(new AtendimentoEmergencia());
        estrategiaService.atender(p);
        view.linha();
    }
}
