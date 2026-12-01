# MediClinic — Padrões Comportamentais (AV3)

Repositório coletivo do grupo para a AV3 de Padrões de Projeto.
Repositório do grupo: https://github.com/Marcelanasci12/mediclinic-padroes-comportamentais
Projeto-base do professor: https://github.com/viniciusjlc/projeto-padroes-comportamentais

**Grupo:** _(nome/número do grupo)_

## Divisão de responsabilidades

| Padrão                  | Atribuído a    | Implementação | Pacote                          | Teste                                      |
|-------------------------|----------------|---------------|---------------------------------|--------------------------------------------|
| Chain of Responsibility | Ana Licia      | Marcela Lima  | `src/br/edu/clinica/chain/`       | `chain.EncaminhamentoChainTest` (9 testes)       |
| Interpreter             | Gabriel Barros | Marcela Lima  | `src/br/edu/clinica/interpreter/` | `interpreter.PrescricaoInterpreterTest` (11 testes) |
| State                   | Marcela Lima   | Marcela Lima  | `src/br/edu/clinica/state/`       | `state.EstadoConsultaTest` (9 testes)            |
| Template Method         | Pedro Rosa     | Marcela Lima  | `src/br/edu/clinica/template/`    | `template.RelatorioTemplateTest` (5 testes)      |
| Strategy                | Raul Crespo    | Marcela Lima  | `src/br/edu/clinica/strategy/`    | `strategy.EstrategiaAtendimentoTest` (6 testes)  |

Cada arquivo criado ou alterado traz no cabeçalho o padrão, a quem foi atribuído e quem implementou.

## Requisitos

- JDK 21 ou superior (o projeto está configurado no IntelliJ com JDK 22).
- Não há dependências externas, nem Maven/Gradle. Os testes usam um mini executor próprio
  (`test/br/edu/clinica/util/MiniTeste.java`) e encerram com código 1 se algum teste falhar.

## Como executar

**IntelliJ:** abra a pasta do projeto e execute `src/br/edu/clinica/main/ClinicaMain.java`.
Para os testes, abra a classe de teste desejada na pasta `test/` (já marcada como pasta de testes) e clique em ▶ Run.

**Terminal — Linux/Mac** (na raiz do projeto):

```bash
javac -encoding UTF-8 -d out $(find src test -name "*.java")

# sistema completo (cada padrão imprime sua seção "== Nome do Padrão — ... ==")
java -cp out br.edu.clinica.main.ClinicaMain

# testes
java -cp out br.edu.clinica.chain.EncaminhamentoChainTest
java -cp out br.edu.clinica.interpreter.PrescricaoInterpreterTest
java -cp out br.edu.clinica.state.EstadoConsultaTest
java -cp out br.edu.clinica.template.RelatorioTemplateTest
java -cp out br.edu.clinica.strategy.EstrategiaAtendimentoTest
```

**Terminal — Windows (PowerShell):**

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src,test -Filter *.java).FullName
java -cp out br.edu.clinica.main.ClinicaMain
java -cp out br.edu.clinica.chain.EncaminhamentoChainTest
# (demais testes: mesmos comandos da seção acima)
```

Total esperado: **40 testes aprovados, 0 falhas**.

---

## Chain of Responsibility — Encaminhamento do paciente
*Atribuído a Ana Licia · implementação: Marcela Lima*

**Problema:** `EncaminhamentoService.encaminhar` apenas imprimia o paciente. Não havia regra de para onde
encaminhá-lo, e colocar todas as regras num único `if/else` acoplaria o service a todos os setores.

**Solução:** uma cadeia de handlers. Cada elo decide se atende ou passa adiante:

```
EmergenciaHandler ──► EspecialistaHandler ──► ClinicoGeralHandler
 (urgência 4 ou 5)      (especialidade indicada)   (todo o resto)
```

- Criados: `chain/EncaminhamentoHandler.java` (handler abstrato), `EmergenciaHandler.java`,
  `EspecialistaHandler.java`, `ClinicoGeralHandler.java`, `SolicitacaoEncaminhamento.java` (requisição)
- Modificados: `service/EncaminhamentoService.java` (monta a cadeia e envia ao primeiro elo),
  `controller/AtendimentoController.java` (método `encaminharPaciente`)
- Verificar: `java -cp out br.edu.clinica.chain.EncaminhamentoChainTest` → 9 aprovados

Saída esperada no `ClinicaMain`:
```
[Service] Bruno (urgência 5) encaminhado para: Pronto-socorro
[Service] Carla (urgência 2) encaminhado para: Especialista: Cardiologia
[Service] Davi (urgência 1) encaminhado para: Clínico geral
```

---

## Interpreter — Prescrição padronizada
*Atribuído a Gabriel Barros · implementação: Marcela Lima*

**Problema:** `PrescricaoService.interpretar` só imprimia o texto `"1cp 8/8h por 5d"`; o sistema não extraía
dose, intervalo e duração nem detectava prescrições mal escritas.

**Solução:** uma gramática simples, com uma classe por regra:

```
prescricao := dose intervalo duracao      → PrescricaoExpressao (não terminal)
dose       := NUMERO (cp | ml | gts)      → DoseExpressao       (terminal)
intervalo  := NUMERO "/" NUMERO "h"       → IntervaloExpressao  (terminal)
duracao    := "por" NUMERO "d"            → DuracaoExpressao    (terminal)
```

- Criados: `interpreter/Expressao.java`, `PrescricaoExpressao.java`, `DoseExpressao.java`,
  `IntervaloExpressao.java`, `DuracaoExpressao.java`, `ContextoPrescricao.java` (contexto),
  `ParserPrescricao.java` (monta a árvore), `PrescricaoInvalidaException.java`
- Modificados: `service/PrescricaoService.java`, `controller/PrescricaoController.java`
- Verificar: `java -cp out br.edu.clinica.interpreter.PrescricaoInterpreterTest` → 11 aprovados

Saída esperada no `ClinicaMain`:
```
[Service] "1cp 8/8h por 5d" => 1 cp a cada 8h por 5 dia(s) => 3 tomada(s)/dia, total de 15 cp
[Service] "10ml 12/12h por 7d" => 10 ml a cada 12h por 7 dia(s) => 2 tomada(s)/dia, total de 140 ml
[Service] Prescrição rejeitada "1cp 7/7h por 5d": O intervalo deve dividir 24h: '7/7h'
```

---

## State — Ciclo de vida da consulta
*Atribuído a Marcela Lima · implementação: Marcela Lima*

**Problema:** o `EstadoConsultaService` controlava o estado da consulta com um `switch` sobre Strings
(`"AGENDADA"`, `"EM_ATENDIMENTO"`, ...). Qualquer código podia chamar `setEstado("...")` com qualquer valor
e o método `cancelar` aceitava cancelar até uma consulta já concluída.

**Solução:** cada estado virou uma classe que decide quais transições são permitidas.

```
AGENDADA ──avancar──► EM_ATENDIMENTO ──avancar──► CONCLUIDA (final)
    │
    └──cancelar──► CANCELADA (final)
```

Qualquer transição fora desse diagrama lança `TransicaoInvalidaException` e o estado não muda.

- Criados: `state/EstadoConsulta.java` (interface State), `EstadoAgendada.java`, `EstadoEmAtendimento.java`,
  `EstadoConcluida.java`, `EstadoCancelada.java`, `TransicaoInvalidaException.java`
- Modificados: `model/Consulta.java` (passou a ser o *Context*), `service/EstadoConsultaService.java`
  (removido o `switch`), `controller/AtendimentoController.java` (método `fluxoEstadosConsulta`)
- Verificar: `java -cp out br.edu.clinica.state.EstadoConsultaTest` → 9 aprovados

Saída esperada no `ClinicaMain`:
```
[Service] Estado: AGENDADA => EM_ATENDIMENTO
[Service] Estado: EM_ATENDIMENTO => CONCLUIDA
[Service] BLOQUEADO ao cancelar: Transição inválida: não é possível cancelar uma consulta no estado CONCLUIDA.
[Service] Estado: AGENDADA => CANCELADA
[Service] BLOQUEADO ao avançar: Transição inválida: não é possível avançar uma consulta no estado CANCELADA.
```

---

## Template Method — Relatórios
*Atribuído a Pedro Rosa · implementação: Marcela Lima*

**Problema:** `RelatorioService` só imprimia uma mensagem fixa. Cada novo relatório (consulta, receita...)
repetiria cabeçalho e rodapé e poderia montar as partes em ordem diferente.

**Solução:** `RelatorioTemplate.gerar()` é o método-template (`final`): cabeçalho → corpo → assinatura (hook)
→ rodapé. As subclasses só implementam `titulo()` e `corpo()`, e podem desligar a assinatura pelo hook
`incluirAssinatura()`.

- Criados: `template/RelatorioTemplate.java` (classe abstrata), `RelatorioConsulta.java` (sem assinatura),
  `RelatorioPrescricao.java` (receita, com assinatura)
- Modificados: `service/RelatorioService.java`, `controller/RelatorioController.java` (método `gerarRelatorio`)
- Verificar: `java -cp out br.edu.clinica.template.RelatorioTemplateTest` → 5 aprovados

Saída esperada no `ClinicaMain`:
```
==== MediClinic | Relatório de Consulta ====
Paciente: Helena (666)
Médico(a): Dr(a). Carlos - Clínico
Data/hora: 10/12/2026 14:30
Situação: AGENDADA
---- Documento gerado pelo sistema MediClinic ----

==== MediClinic | Receita / Prescrição ====
Paciente: Helena (666)
Prescrito por: Dr(a). Carlos - Clínico (CRM-1234)
Uso: 1cp 8/8h por 5d
Assinatura: ______________________
---- Documento gerado pelo sistema MediClinic ----
```

---

## Strategy — Modalidades de atendimento
*Atribuído a Raul Crespo · implementação: Marcela Lima*

**Problema:** `EstrategiaAtendimentoService` tinha um método por modalidade (`atenderPresencial`,
`atenderTelemedicina`, `atenderEmergencia`); quem chamava precisava saber qual método usar, e uma nova
modalidade exigiria alterar o service.

**Solução:** a interface `EstrategiaAtendimento` com uma implementação por modalidade. O service (Context)
guarda a estratégia atual e delega; ela é trocada em tempo de execução com `setEstrategia(...)`.

- Criados: `strategy/EstrategiaAtendimento.java` (interface), `AtendimentoPresencial.java`,
  `AtendimentoTelemedicina.java`, `AtendimentoEmergencia.java`
- Modificados: `service/EstrategiaAtendimentoService.java` (Context), `controller/AtendimentoController.java`
  (método `atendimentoComEstrategia`)
- Verificar: `java -cp out br.edu.clinica.strategy.EstrategiaAtendimentoTest` → 6 aprovados

Saída esperada no `ClinicaMain`:
```
[Service] Presencial (espera máx. 30 min): Check-in de Igor na recepção, sala de espera e consulta no consultório
[Service] Telemedicina (espera máx. 15 min): Link de videochamada enviado para Igor; receita emitida em formato digital
[Service] Emergência (espera máx. 0 min): Igor atendido(a) imediatamente, sem agendamento, com equipe de plantão
```
