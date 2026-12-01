package br.edu.clinica.controller;

import br.edu.clinica.model.Prescricao;
import br.edu.clinica.service.PrescricaoService;
import br.edu.clinica.view.ConsoleView;

public class PrescricaoController {
    private final ConsoleView view = new ConsoleView();
    private final PrescricaoService prescricaoService = new PrescricaoService();

    public void interpretarPrescricao(){
        // PADRÃO INTERPRETER — Padrão atribuído a: Gabriel Barros | Implementação: Marcela Lima
        view.titulo("Interpreter — Prescrição");
        prescricaoService.interpretar(new Prescricao("1cp 8/8h por 5d"));
        prescricaoService.interpretar(new Prescricao("10ml 12/12h por 7d"));
        prescricaoService.interpretar(new Prescricao("1cp 7/7h por 5d")); // inválida: 7h não divide 24h
        view.linha();
    }
}
