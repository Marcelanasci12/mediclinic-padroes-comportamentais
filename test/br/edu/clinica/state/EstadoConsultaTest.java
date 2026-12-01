package br.edu.clinica.state;

import br.edu.clinica.model.Consulta;
import br.edu.clinica.model.Medico;
import br.edu.clinica.model.Paciente;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Testes automatizados do PADRÃO STATE — Responsável: Marcela Lima
 *
 * Não depende de bibliotecas externas (o projeto-base não usa Maven/Gradle).
 * Execução (na raiz do projeto):
 *   javac -d out src/br/edu/clinica/model/*.java src/br/edu/clinica/state/*.java test/br/edu/clinica/state/*.java
 *   java -cp out br.edu.clinica.state.EstadoConsultaTest
 * Sai com código 1 se algum teste falhar.
 */
public class EstadoConsultaTest {

    private static int aprovados = 0;
    private static final List<String> falhas = new ArrayList<>();

    public static void main(String[] args) {
        teste("Nova consulta começa AGENDADA", () -> {
            Consulta c = novaConsulta();
            iguais("AGENDADA", c.getNomeEstado());
            verdadeiro(c.getEstado() instanceof EstadoAgendada, "estado deve ser EstadoAgendada");
        });

        teste("AGENDADA --avancar--> EM_ATENDIMENTO", () -> {
            Consulta c = novaConsulta();
            c.avancar();
            iguais("EM_ATENDIMENTO", c.getNomeEstado());
        });

        teste("EM_ATENDIMENTO --avancar--> CONCLUIDA (estado final)", () -> {
            Consulta c = novaConsulta();
            c.avancar();
            c.avancar();
            iguais("CONCLUIDA", c.getNomeEstado());
            verdadeiro(c.getEstado().isFinal(), "CONCLUIDA deve ser final");
        });

        teste("AGENDADA --cancelar--> CANCELADA (estado final)", () -> {
            Consulta c = novaConsulta();
            c.cancelar();
            iguais("CANCELADA", c.getNomeEstado());
            verdadeiro(c.getEstado().isFinal(), "CANCELADA deve ser final");
        });

        teste("EM_ATENDIMENTO não pode ser cancelada", () -> {
            Consulta c = novaConsulta();
            c.avancar();
            deveLancar(c::cancelar);
            iguais("EM_ATENDIMENTO", c.getNomeEstado()); // estado não muda
        });

        teste("CONCLUIDA não pode ser cancelada (bug da versão com String)", () -> {
            Consulta c = novaConsulta();
            c.avancar();
            c.avancar();
            deveLancar(c::cancelar);
            iguais("CONCLUIDA", c.getNomeEstado());
        });

        teste("CONCLUIDA não pode avançar", () -> {
            Consulta c = novaConsulta();
            c.avancar();
            c.avancar();
            deveLancar(c::avancar);
            iguais("CONCLUIDA", c.getNomeEstado());
        });

        teste("CANCELADA não pode avançar nem ser cancelada de novo", () -> {
            Consulta c = novaConsulta();
            c.cancelar();
            deveLancar(c::avancar);
            deveLancar(c::cancelar);
            iguais("CANCELADA", c.getNomeEstado());
        });

        teste("toString mostra o nome do estado atual", () -> {
            Consulta c = novaConsulta();
            c.avancar();
            verdadeiro(c.toString().endsWith("[EM_ATENDIMENTO]"), "toString: " + c);
        });

        System.out.println();
        System.out.println("Resultado: " + aprovados + " aprovados, " + falhas.size() + " falharam.");
        if (!falhas.isEmpty()) {
            falhas.forEach(f -> System.out.println("  FALHOU: " + f));
            System.exit(1);
        }
    }

    // ---------------- utilitários ----------------

    private static Consulta novaConsulta() {
        return new Consulta(new Paciente("Teste", "000"),
                new Medico("Dra. Teste", "CRM-0000", "Clínico"),
                LocalDateTime.now().plusDays(1));
    }

    private static void teste(String nome, Runnable corpo) {
        try {
            corpo.run();
            aprovados++;
            System.out.println("[OK]    " + nome);
        } catch (AssertionError | RuntimeException e) {
            falhas.add(nome + " -> " + e.getMessage());
            System.out.println("[FALHA] " + nome + " -> " + e.getMessage());
        }
    }

    private static void iguais(String esperado, String obtido) {
        if (!esperado.equals(obtido))
            throw new AssertionError("esperado " + esperado + ", obtido " + obtido);
    }

    private static void verdadeiro(boolean condicao, String msg) {
        if (!condicao) throw new AssertionError(msg);
    }

    private static void deveLancar(Runnable acao) {
        try {
            acao.run();
        } catch (TransicaoInvalidaException esperado) {
            return;
        }
        throw new AssertionError("deveria lançar TransicaoInvalidaException");
    }
}
