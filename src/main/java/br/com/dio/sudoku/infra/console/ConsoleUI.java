package br.com.dio.sudoku.infra.console;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.usecase.*;

import java.util.Scanner;

public class ConsoleUI {
  private final Board board;
  private final ConsoleRenderer renderer = new ConsoleRenderer();
  private final PlaceNumberUseCase placer = new PlaceNumberUseCase();
  private final RemoveNumberUseCase remover = new RemoveNumberUseCase();
  private final ClearBoardUseCase clearer = new ClearBoardUseCase();
  private final CheckStatusUseCase status = new CheckStatusUseCase();
  private final FinalizeGameUseCase finalizer = new FinalizeGameUseCase();
  private final DemoScenariosUseCase demo = new DemoScenariosUseCase();

  public ConsoleUI(Board board) { this.board = board; }

  public void start() {
    Scanner sc = new Scanner(System.in);
    boolean running = true;
    System.out.println(renderer.render(board));
    while (running) {
      System.out.println("1) Iniciar novo jogo | 2) Colocar número | 3) Remover número | 4) Verificar jogo | 5) Verificar status | 6) Limpar | 7) Finalizar | 8) Demo ganhar | 9) Demo perder | 0) Sair");
      String opt = sc.nextLine();
      switch (opt) {
        case "1" -> {
          System.out.println("Jogo iniciado com números fixos fornecidos.");
          System.out.println(renderer.render(board));
        }
        case "2" -> {
          System.out.println("Informe número, linha, coluna (ex: 5 0 0)");
          String[] parts = sc.nextLine().trim().split("\\s+");
          if (parts.length == 3) {
            int v = parse(parts[0]);
            int r = parse(parts[1]);
            int c = parse(parts[2]);
            boolean ok = placer.place(board, r, c, v);
            System.out.println(ok ? "OK" : "Inválido ou posição bloqueada");
            System.out.println(renderer.render(board));
          }
        }
        case "3" -> {
          System.out.println("Informe linha e coluna (ex: 0 0)");
          String[] parts = sc.nextLine().trim().split("\\s+");
          if (parts.length == 2) {
            int r = parse(parts[0]);
            int c = parse(parts[1]);
            boolean ok = remover.remove(board, r, c);
            System.out.println(ok ? "OK" : "Não permitido remover número fixo ou fora do tabuleiro");
            System.out.println(renderer.render(board));
          }
        }
        case "4" -> System.out.println(renderer.render(board));
        case "5" -> {
          CheckStatusUseCase.Status s = status.check(board);
          System.out.println("Status: " + s.type() + (s.hasErrors() ? " com erro" : ""));
        }
        case "6" -> {
          clearer.clear(board);
          System.out.println("Jogadas removidas");
          System.out.println(renderer.render(board));
        }
        case "7" -> {
          boolean ok = finalizer.canFinalize(board);
          System.out.println(ok ? "Finalizado com sucesso" : "Faltam números válidos ou há conflitos");
          if (ok) running = false;
        }
        case "8" -> {
          demo.loadWin(board);
          System.out.println("Cenário de vitória carregado");
          System.out.println(renderer.render(board));
        }
        case "9" -> {
          demo.loadLose(board);
          System.out.println("Cenário de derrota carregado (conflitos presentes)");
          System.out.println(renderer.render(board));
        }
        case "0" -> running = false;
        default -> {}
      }
    }
  }

  private int parse(String s) { try { return Integer.parseInt(s); } catch (Exception e) { return -1; } }
}
