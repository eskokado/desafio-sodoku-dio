# Sudoku App (Java 21)

Aplicação de Sudoku construída com arquitetura limpa, POO, interfaces e casos de uso independentes, com UIs de Console e Swing. Compatível com Java 21 e Maven.

## Requisitos
- Java 21 instalado (`java -version` deve reportar 21)
- Maven 3.9+ (`mvn -version`)
- Windows, Linux ou macOS

## Instalação
- Clonar/abrir o projeto
- Rodar build e testes:
  - `mvn -q test`
  - `mvn -q package`

## Comandos Úteis
- Testes: `mvn -q test`
- Build: `mvn -q package`
- Formatos de números fixos aceitos nos argumentos:
  - `linha,coluna,valor` (ex.: `0,0,5`)
  - `linha:coluna=valor` (ex.: `0:0=5`)
- Indexação de `linha` e `coluna`: 0–8

### Execução por SO
- Windows (PowerShell):
  - Console: `mvn -q exec:java -D"exec.args=0,0,5 0,1,3"`
  - Swing: `mvn -q exec:java -D"exec.args=--ui=swing 0,0,5 0,1,3"`
  - Swing demo vitória: `mvn -q exec:java -D"exec.args=--ui=swing --scenario=win"`
  - Swing demo derrota: `mvn -q exec:java -D"exec.args=--ui=swing --scenario=lose"`
- Windows (CMD):
  - Console: `mvn -q exec:java -Dexec.args="0,0,5 0,1,3"`
  - Swing: `mvn -q exec:java -Dexec.args="--ui=swing 0,0,5 0,1,3"`
  - Swing demo vitória: `mvn -q exec:java -Dexec.args="--ui=swing --scenario=win"`
  - Swing demo derrota: `mvn -q exec:java -Dexec.args="--ui=swing --scenario=lose"`
- Linux/macOS (bash/zsh):
  - Console: `mvn -q exec:java -Dexec.args='0,0,5 0,1,3'`
  - Swing: `mvn -q exec:java -Dexec.args='--ui=swing 0,0,5 0,1,3'`
  - Swing demo vitória: `mvn -q exec:java -Dexec.args='--ui=swing --scenario=win'`
  - Swing demo derrota: `mvn -q exec:java -Dexec.args='--ui=swing --scenario=lose'`

Observação: em PowerShell, garanta que toda a propriedade `exec.args` (incluindo espaços) esteja entre aspas para evitar que o Maven interprete `.args=...` como fase.

## Execução (Console)
- Ao iniciar, o tabuleiro é exibido com números fixos entre parênteses.
- Menu interativo:
  - `1` Iniciar novo jogo
  - `2` Colocar número (informar `valor linha coluna`)
  - `3` Remover número (informar `linha coluna`)
  - `4` Verificar jogo (imprime tabuleiro)
  - `5` Verificar status (`NAO_INICIADO`, `INCOMPLETO`, `COMPLETO` + indicação de erro)
  - `6` Limpar (remove jogadas do usuário)
  - `7` Finalizar (só encerra se completo sem conflitos)
  - `8` Demo ganhar (carrega tabuleiro vencedor)
  - `9` Demo perder (carrega tabuleiro com conflito)
  - `0` Sair

## Arquitetura Limpa
- Camadas e responsabilidades:
  - `app`: bootstrap, parsing de args e seleção de UI
  - `domain`: entidades `Board`, `Cell`, `Position`
  - `service`: portas `SudokuValidator` e implementação `ClassicSudokuValidator`
  - `usecase`: casos de uso (iniciar, colocar, remover, limpar, status, finalizar)
  - `infra`: UIs (console e swing) e renderização

### Principais pontos de código
- Bootstrap: `src/main/java/br/com/dio/sudoku/app/Main.java`
- Validador clássico: `src/main/java/br/com/dio/sudoku/service/ClassicSudokuValidator.java`
- Casos de uso: `src/main/java/br/com/dio/sudoku/usecase/`
- UI Console: `src/main/java/br/com/dio/sudoku/infra/console/ConsoleUI.java`
- UI Swing: `src/main/java/br/com/dio/sudoku/infra/swing/SwingUI.java`
- Cenários de demonstração: `src/main/java/br/com/dio/sudoku/usecase/DemoScenariosUseCase.java`

## Diagramas

### Casos de Uso (Mermaid)
```mermaid
flowchart TD
  Jogador([Jogador])
  subgraph Sudoku
    INJ[Iniciar novo jogo]
    COL[Colocar número]
    REM[Remover número]
    VERJ[Verificar jogo]
    VERS[Verificar status]
    LIM[Limpar]
    FIN[Finalizar]
  end
  Jogador --> INJ
  Jogador --> COL
  Jogador --> REM
  Jogador --> VERJ
  Jogador --> VERS
  Jogador --> LIM
  Jogador --> FIN
```

### Classes (Mermaid)
```mermaid
classDiagram
  class Board {
    +cell(int,int) Cell
    +get(int,int) int
    +set(int,int,int) void
    +isFixed(int,int) boolean
    +setFixed(int,int,boolean) void
    +clearUserMoves() void
  }
  class Cell {
    -value int
    -fixed boolean
    -notes Set<Integer>
    +getValue() int
    +setValue(int)
    +isFixed() boolean
    +setFixed(boolean)
    +getNotes() Set<Integer>
    +clearNotes() void
  }
  class Position { +row() int +col() int }
  class SudokuValidator {
    <<interface>>
    +isValidPlacement(Board, Position, int) boolean
    +hasErrors(Board) boolean
    +isComplete(Board) boolean
  }
  class ClassicSudokuValidator
  class StartGameUseCase
  class PlaceNumberUseCase
  class RemoveNumberUseCase
  class ClearBoardUseCase
  class CheckStatusUseCase
  class FinalizeGameUseCase
  class ConsoleUI
  class SwingUI

  Board o-- Cell
  ClassicSudokuValidator ..|> SudokuValidator
  ConsoleUI --> Board
  SwingUI --> Board
  PlaceNumberUseCase --> Board
  RemoveNumberUseCase --> Board
  ClearBoardUseCase --> Board
  CheckStatusUseCase --> Board
  FinalizeGameUseCase --> Board
```

### Sequência: Iniciar Jogo (Mermaid)
```mermaid
sequenceDiagram
  actor Jogador
  participant Main
  participant StartGameUseCase
  participant Board
  participant UI

  Jogador->>Main: Executa com args fixos / --ui=swing
  Main->>StartGameUseCase: start(fixed)
  StartGameUseCase->>Board: cria tabuleiro e define números fixos
  StartGameUseCase-->>Main: retorna Board
  alt UI Swing
    Main->>UI: new SwingUI(board).start()
  else UI Console
    Main->>UI: new ConsoleUI(board).start()
  end
  UI->>Jogador: Exibe tabuleiro inicial e controles
```

## Estrutura de Pastas
```
./
├─ pom.xml
├─ README.md
├─ src
│  ├─ main
│  │  ├─ java
│  │  │  └─ br/com/dio/sudoku
│  │  │     ├─ app/Main.java
│  │  │     ├─ domain/{Board,Cell,Position}.java
│  │  │     ├─ service/{SudokuValidator,ClassicSudokuValidator}.java
│  │  │     ├─ usecase/*.java
│  │  │     └─ infra
│  │  │        ├─ console/{ConsoleUI,ConsoleRenderer}.java
│  │  │        └─ swing/SwingUI.java
│  └─ test
│     └─ java/br/com/dio/sudoku/ValidatorTest.java
└─ .env.example
```

## Testes
- JUnit 5 cobrindo detecção de conflitos e completude.
- Rodar: `mvn -q test`

## Entradas (args)
- Exemplos:
  - Windows (PowerShell): `mvn -q exec:java -D"exec.args=0,0,5 0,1,3 1:3=7"`
  - Windows (CMD): `mvn -q exec:java -Dexec.args="0,0,5 0,1,3 1:3=7"`
  - Linux/macOS: `mvn -q exec:java -Dexec.args='0,0,5 0,1,3 1:3=7'`

## Configuração por Ambiente
- Não há variáveis obrigatórias no momento.
- `.env.example` incluído para referência; preferir `args` de linha de comando.

## Extras e Roadmap
- UI Swing com rascunho por célula implementada.
- Próximos passos sugeridos:
  - Persistir estado do jogo em arquivo (JSON)
  - Atalhos na Swing para remover número e limpar célula
  - Mais testes de casos limite
  - Botão/flow de demo automática também no console

## Licença
- Uso educacional e acadêmico.
