package br.edu.clinica.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Mini executor de testes, sem bibliotecas externas
 * (o projeto-base não usa Maven/Gradle, então não há JUnit disponível).
 * Usado pelos testes de Chain of Responsibility, Interpreter, Template Method e Strategy.
 */
public final class MiniTeste {

    private static int aprovados = 0;
    private static final List<String> falhas = new ArrayList<>();

    private MiniTeste() {}

    public interface Corpo { void executar() throws Exception; }

    public static void teste(String nome, Corpo corpo) {
        try {
            corpo.executar();
            aprovados++;
            System.out.println("[OK]    " + nome);
        } catch (Throwable e) {
            falhas.add(nome + " -> " + e.getMessage());
            System.out.println("[FALHA] " + nome + " -> " + e.getMessage());
        }
    }

    public static void iguais(Object esperado, Object obtido) {
        if (esperado == null ? obtido != null : !esperado.equals(obtido))
            throw new AssertionError("esperado <" + esperado + ">, obtido <" + obtido + ">");
    }

    public static void verdadeiro(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError(mensagem);
    }

    public static void deveLancar(Class<? extends Throwable> tipo, Corpo acao) {
        try {
            acao.executar();
        } catch (Throwable e) {
            if (tipo.isInstance(e)) return;
            throw new AssertionError("esperava " + tipo.getSimpleName() + ", veio " + e);
        }
        throw new AssertionError("deveria lançar " + tipo.getSimpleName());
    }

    /** Mostra o resumo e encerra com código 1 se houve falha. */
    public static void finalizar() {
        System.out.println();
        System.out.println("Resultado: " + aprovados + " aprovados, " + falhas.size() + " falharam.");
        if (!falhas.isEmpty()) {
            falhas.forEach(f -> System.out.println("  FALHOU: " + f));
            System.exit(1);
        }
    }
}
