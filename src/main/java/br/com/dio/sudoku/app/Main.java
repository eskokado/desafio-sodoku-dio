package br.com.dio.sudoku.app;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.domain.Position;
import br.com.dio.sudoku.usecase.StartGameUseCase;
import br.com.dio.sudoku.infra.console.ConsoleUI;
import br.com.dio.sudoku.infra.swing.SwingUI;
import br.com.dio.sudoku.usecase.DemoScenariosUseCase;

import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {
    List<int[]> fixed = new ArrayList<>();
    boolean swing = false;
    String scenario = null;
    for (String arg : args) {
      if (arg.equalsIgnoreCase("--ui=swing")) {
        swing = true;
        continue;
      }
      if (arg.startsWith("--scenario=")) {
        String[] kv = arg.split("=",2);
        if (kv.length == 2) scenario = kv[1].trim();
        continue;
      }
      String t = arg.trim();
      if (t.isEmpty()) continue;
      String[] p1 = t.split("=");
      String lhs = p1.length == 2 ? p1[0] : t;
      String valStr = p1.length == 2 ? p1[1] : null;
      String[] rc = lhs.split(",|:");
      if (rc.length == 3) {
        try {
          int r = Integer.parseInt(rc[0]);
          int c = Integer.parseInt(rc[1]);
          int v = Integer.parseInt(rc[2]);
          fixed.add(new int[]{r, c, v});
        } catch (NumberFormatException ignored) { }
      } else if (rc.length == 2 && valStr != null) {
        try {
          int r = Integer.parseInt(rc[0]);
          int c = Integer.parseInt(rc[1]);
          int v = Integer.parseInt(valStr);
          fixed.add(new int[]{r, c, v});
        } catch (NumberFormatException ignored) { }
      }
    }
    Board board = new StartGameUseCase().start(fixed);
    if (scenario != null) {
      DemoScenariosUseCase demo = new DemoScenariosUseCase();
      if (scenario.equalsIgnoreCase("win")) demo.loadWin(board);
      else if (scenario.equalsIgnoreCase("lose")) demo.loadLose(board);
    }
    if (swing) {
      new SwingUI(board).start();
    } else {
      new ConsoleUI(board).start();
    }
  }
}
