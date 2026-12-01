package br.edu.clinica.model;

import br.edu.clinica.state.EstadoAgendada;
import br.edu.clinica.state.EstadoConsulta;

import java.time.LocalDateTime;

/**
 * Consulta — no padrão STATE, esta classe é o "Context".
 * Alteração (Marcela Lima): o estado deixou de ser uma String e passou a ser
 * um objeto EstadoConsulta; as ações avancar()/cancelar() são delegadas a ele.
 */
public class Consulta {
    private final Paciente paciente;
    private final Medico medico;
    private LocalDateTime dataHora;
    private EstadoConsulta estado;

    public Consulta(Paciente p, Medico m, LocalDateTime dh) {
        this.paciente = p; this.medico = m; this.dataHora = dh;
        this.estado = new EstadoAgendada();
    }

    public Paciente getPaciente(){ return paciente; }
    public Medico getMedico(){ return medico; }
    public LocalDateTime getDataHora(){ return dataHora; }
    public void setDataHora(LocalDateTime dh){ this.dataHora = dh; }

    // ---- PADRÃO STATE: delegação para o estado atual ----
    public void avancar(){ estado.avancar(this); }
    public void cancelar(){ estado.cancelar(this); }

    public EstadoConsulta getEstado(){ return estado; }
    public String getNomeEstado(){ return estado.getNome(); }

    /** Chamado pelos próprios estados para efetuar a transição. */
    public void alterarEstado(EstadoConsulta novoEstado){ this.estado = novoEstado; }

    @Override public String toString(){
        return paciente.getNome() + " com " + medico + " em " + dataHora + " [" + estado.getNome() + "]";
    }
}
