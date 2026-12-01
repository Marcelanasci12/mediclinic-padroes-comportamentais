package br.edu.clinica.interpreter;

import static br.edu.clinica.util.MiniTeste.*;

/**
 * Testes do PADRÃO INTERPRETER.
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 */
public class PrescricaoInterpreterTest {

    public static void main(String[] args) {
        ParserPrescricao parser = new ParserPrescricao();

        teste("\"1cp 8/8h por 5d\" => 1 cp, 8h, 5 dias, 3 tomadas/dia, 15 cp", () -> {
            ContextoPrescricao c = parser.interpretar("1cp 8/8h por 5d");
            iguais(1, c.getQuantidade());
            iguais("cp", c.getUnidade());
            iguais(8, c.getIntervaloHoras());
            iguais(5, c.getDias());
            iguais(3, c.getTomadasPorDia());
            iguais(15, c.getTotalUnidades());
        });

        teste("\"10ml 12/12h por 7d\" => total de 140 ml", () -> {
            ContextoPrescricao c = parser.interpretar("10ml 12/12h por 7d");
            iguais("ml", c.getUnidade());
            iguais(140, c.getTotalUnidades());
        });

        teste("Aceita maiúsculas e espaços extras", () ->
                iguais(24, parser.interpretar("  2CP   6/6H  POR  3D ").getTotalUnidades()));

        teste("Parser monta a árvore com a expressão não terminal na raiz", () ->
                verdadeiro(parser.parse("1cp 8/8h por 5d") instanceof PrescricaoExpressao, "raiz deve ser PrescricaoExpressao"));

        teste("Expressão terminal funciona isolada", () -> {
            ContextoPrescricao c = new ContextoPrescricao();
            new IntervaloExpressao("6/6h").interpretar(c);
            iguais(4, c.getTomadasPorDia());
        });

        teste("Unidade desconhecida é rejeitada", () ->
                deveLancar(PrescricaoInvalidaException.class, () -> parser.interpretar("1xx 8/8h por 5d")));

        teste("Intervalo que não divide 24h é rejeitado", () ->
                deveLancar(PrescricaoInvalidaException.class, () -> parser.interpretar("1cp 7/7h por 5d")));

        teste("Intervalo com números diferentes é rejeitado", () ->
                deveLancar(PrescricaoInvalidaException.class, () -> parser.interpretar("1cp 8/6h por 5d")));

        teste("Duração sem 'por' é rejeitada", () ->
                deveLancar(PrescricaoInvalidaException.class, () -> parser.interpretar("1cp 8/8h durante 5d")));

        teste("Texto incompleto é rejeitado", () ->
                deveLancar(PrescricaoInvalidaException.class, () -> parser.interpretar("1cp 8/8h")));

        teste("Dose zero é rejeitada", () ->
                deveLancar(PrescricaoInvalidaException.class, () -> parser.interpretar("0cp 8/8h por 5d")));

        finalizar();
    }
}
