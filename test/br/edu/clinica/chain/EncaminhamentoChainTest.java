package br.edu.clinica.chain;

import br.edu.clinica.model.Paciente;
import br.edu.clinica.service.EncaminhamentoService;

import static br.edu.clinica.util.MiniTeste.*;

/**
 * Testes do PADRÃO CHAIN OF RESPONSIBILITY.
 * Padrão atribuído a: Ana Licia | Implementação: Marcela Lima
 */
public class EncaminhamentoChainTest {

    public static void main(String[] args) {
        EncaminhamentoHandler cadeia = EncaminhamentoService.criarCadeiaPadrao();
        Paciente p = new Paciente("Teste", "000");

        teste("Urgência 5 vai para o pronto-socorro", () ->
                iguais("Pronto-socorro", cadeia.encaminhar(new SolicitacaoEncaminhamento(p, 5, null))));

        teste("Urgência 4 com especialidade ainda vai para o pronto-socorro (emergência tem prioridade)", () ->
                iguais("Pronto-socorro", cadeia.encaminhar(new SolicitacaoEncaminhamento(p, 4, "Cardiologia"))));

        teste("Não urgente com especialidade vai para o especialista", () ->
                iguais("Especialista: Ortopedia", cadeia.encaminhar(new SolicitacaoEncaminhamento(p, 2, "Ortopedia"))));

        teste("Não urgente sem especialidade cai no clínico geral (fim da cadeia)", () ->
                iguais("Clínico geral", cadeia.encaminhar(new SolicitacaoEncaminhamento(p, 1, null))));

        teste("Especialidade em branco é tratada como ausente", () ->
                iguais("Clínico geral", cadeia.encaminhar(new SolicitacaoEncaminhamento(p, 3, "  "))));

        teste("Cadeia sem quem trate lança exceção", () -> {
            EncaminhamentoHandler soEmergencia = new EmergenciaHandler();
            deveLancar(IllegalStateException.class,
                    () -> soEmergencia.encaminhar(new SolicitacaoEncaminhamento(p, 1, null)));
        });

        teste("A cadeia é configurável: sem o elo de especialista, o caso vai ao clínico", () -> {
            EncaminhamentoHandler semEspecialista = new EmergenciaHandler();
            semEspecialista.setProximo(new ClinicoGeralHandler());
            iguais("Clínico geral", semEspecialista.encaminhar(new SolicitacaoEncaminhamento(p, 2, "Ortopedia")));
        });

        teste("Urgência fora de 1 a 5 é rejeitada", () ->
                deveLancar(IllegalArgumentException.class, () -> new SolicitacaoEncaminhamento(p, 7, null)));

        teste("Service usa a cadeia e devolve o destino", () ->
                iguais("Especialista: Dermatologia",
                        new EncaminhamentoService().encaminhar(new SolicitacaoEncaminhamento(p, 2, "Dermatologia"))));

        finalizar();
    }
}
