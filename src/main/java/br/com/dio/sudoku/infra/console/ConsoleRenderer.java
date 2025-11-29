package br.com.dio.sudoku.infra.console;

import br.com.dio.sudoku.domain.Board;

public class ConsoleRenderer {
  public String render(Board board) {
    StringBuilder sb = new StringBuilder();
    for (int r = 0; r < 9; r++) {
      if (r % 3 == 0) sb.append("+-------+-------+-------+\n");
      for (int c = 0; c < 9; c++) {
        if (c % 3 == 0) sb.append("|");
        int v = board.get(r, c);
        boolean fixed = board.isFixed(r, c);
        String s = v == 0 ? " . " : (fixed ? "(" + v + ")" : " " + v + " ");
        sb.append(s);
      }
      sb.append("|\n");
    }
    sb.append("+-------+-------+-------+");
    return sb.toString();
  }
}
