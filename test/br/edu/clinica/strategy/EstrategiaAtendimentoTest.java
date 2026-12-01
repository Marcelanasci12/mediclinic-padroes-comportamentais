package br.edu.clinica.strategy;

import br.edu.clinica.model.Paciente;
import br.edu.clinica.service.EstrategiaAtendimentoService;

import static br.edu.clinica.util.MiniTeste.*;

/**
 * Testes do PADRÃO STRATEGY.
 * Padrão atribuído a: Raul Crespo | Implementação: Marcela Lima
 */
public class EstrategiaAtendimentoTest {

    public static void main(String[] args) {
        Paciente p = new Paciente("Igor", "555");

        teste("Service começa com a estratégia presencial", () ->
                verdadeiro(new EstrategiaAtendimentoService().getEstrategia() instanceof AtendimentoPresencial,
                        "estratégia padrão deve ser presencial"));

        teste("Cada estratégia produz um atendimento diferente", () -> {
            verdadeiro(new AtendimentoPresencial().atender(p).contains("recepção"), "presencial passa pela recepção");
            verdadeiro(new AtendimentoTelemedicina().atender(p).contains("videochamada"), "telemedicina envia link");
            verdadeiro(new AtendimentoEmergencia().atender(p).contains("imediatamente"), "emergência é imediata");
        });

        teste("Troca de estratégia em tempo de execução muda o comportamento do mesmo service", () -> {
            EstrategiaAtendimentoService service = new EstrategiaAtendimentoService();
            String antes = service.atender(p);
            service.setEstrategia(new AtendimentoTelemedicina());
            String depois = service.atender(p);
            verdadeiro(!antes.equals(depois), "o resultado deveria mudar após trocar a estratégia");
            iguais("Telemedicina", service.getEstrategia().getNome());
        });

        teste("Emergência tem espera zero e é a menor entre as modalidades", () -> {
            iguais(0, new AtendimentoEmergencia().tempoMaximoEsperaMinutos());
            verdadeiro(new AtendimentoTelemedicina().tempoMaximoEsperaMinutos()
                    < new AtendimentoPresencial().tempoMaximoEsperaMinutos(), "telemedicina espera menos que presencial");
        });

        teste("Estratégia nula é rejeitada", () ->
                deveLancar(IllegalArgumentException.class, () -> new EstrategiaAtendimentoService().setEstrategia(null)));

        teste("Nova modalidade entra sem alterar o service", () -> {
            EstrategiaAtendimento domiciliar = new EstrategiaAtendimento() {
                public String atender(Paciente pac) { return "Visita domiciliar para " + pac.getNome(); }
                public String getNome() { return "Domiciliar"; }
                public int tempoMaximoEsperaMinutos() { return 120; }
            };
            iguais("Visita domiciliar para Igor", new EstrategiaAtendimentoService(domiciliar).atender(p));
        });

        finalizar();
    }
}
