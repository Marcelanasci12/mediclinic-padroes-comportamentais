package br.edu.clinica.interpreter;

/**
 * PADRÃO INTERPRETER — Contexto.
 * Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
 *
 * Guarda o resultado da interpretação. Cada expressão preenche a sua parte.
 */
public class ContextoPrescricao {
    private int quantidade;
    private String unidade;
    private int intervaloHoras;
    private int dias;

    void setDose(int quantidade, String unidade) { this.quantidade = quantidade; this.unidade = unidade; }
    void setIntervaloHoras(int intervaloHoras) { this.intervaloHoras = intervaloHoras; }
    void setDias(int dias) { this.dias = dias; }

    public int getQuantidade() { return quantidade; }
    public String getUnidade() { return unidade; }
    public int getIntervaloHoras() { return intervaloHoras; }
    public int getDias() { return dias; }

    /** Tomadas por dia: 24h divididas pelo intervalo. */
    public int getTomadasPorDia() { return 24 / intervaloHoras; }

    /** Total de unidades necessárias para todo o tratamento. */
    public int getTotalUnidades() { return quantidade * getTomadasPorDia() * dias; }

    @Override
    public String toString() {
        return quantidade + " " + unidade + " a cada " + intervaloHoras + "h por " + dias + " dia(s)"
                + " => " + getTomadasPorDia() + " tomada(s)/dia, total de " + getTotalUnidades() + " " + unidade;
    }
}
