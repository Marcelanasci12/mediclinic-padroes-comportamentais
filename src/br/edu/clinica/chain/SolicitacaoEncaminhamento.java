package br.edu.clinica.chain;

import br.edu.clinica.model.Paciente;

/**
 * PADRÃO CHAIN OF RESPONSIBILITY — requisição que percorre a cadeia.
 * Padrão atribuído a: Ana Licia | Implementação: Marcela Lima
 *
 * Reúne o que a triagem informou sobre o paciente:
 *  - urgência de 1 (não urgente) a 5 (emergência);
 *  - especialidade necessária (pode ser null quando não há indicação).
 */
public class SolicitacaoEncaminhamento {
    private final Paciente paciente;
    private final int urgencia;
    private final String especialidade;

    public SolicitacaoEncaminhamento(Paciente paciente, int urgencia, String especialidade) {
        if (urgencia < 1 || urgencia > 5)
            throw new IllegalArgumentException("Urgência deve estar entre 1 e 5: " + urgencia);
        this.paciente = paciente;
        this.urgencia = urgencia;
        this.especialidade = especialidade;
    }

    public Paciente getPaciente() { return paciente; }
    public int getUrgencia() { return urgencia; }
    public String getEspecialidade() { return especialidade; }
    public boolean precisaDeEspecialista() { return especialidade != null && !especialidade.isBlank(); }
}
