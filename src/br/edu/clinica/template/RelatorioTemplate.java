package br.edu.clinica.template;

import java.util.ArrayList;
import java.util.List;

/**
 * PADRÃO TEMPLATE METHOD — classe abstrata com o esqueleto do relatório.
 * Padrão atribuído a: Pedro Rosa | Implementação: Marcela Lima
 *
 * gerar() é o método-template: fixa a ordem cabeçalho -> corpo -> rodapé
 * e é final, para que nenhuma subclasse altere essa sequência.
 * As subclasses só preenchem os passos que variam.
 */
public abstract class RelatorioTemplate {

    public static final String CLINICA = "MediClinic";

    public final String gerar() {
        List<String> linhas = new ArrayList<>();
        cabecalho(linhas);
        corpo(linhas);
        if (incluirAssinatura()) {
            linhas.add("Assinatura: ______________________");
        }
        rodape(linhas);
        return String.join(System.lineSeparator(), linhas);
    }

    /** Passo comum a todos os relatórios (pode ser reaproveitado sem sobrescrever). */
    protected void cabecalho(List<String> linhas) {
        linhas.add("==== " + CLINICA + " | " + titulo() + " ====");
    }

    /** Passo comum a todos os relatórios. */
    protected void rodape(List<String> linhas) {
        linhas.add("---- Documento gerado pelo sistema " + CLINICA + " ----");
    }

    /** Passos obrigatórios: cada tipo de relatório define os seus. */
    protected abstract String titulo();

    protected abstract void corpo(List<String> linhas);

    /** Hook: por padrão o relatório tem linha de assinatura; subclasses podem desligar. */
    protected boolean incluirAssinatura() {
        return true;
    }
}
