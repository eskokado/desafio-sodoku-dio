package br.com.dio.sudoku.usecase;

import br.com.dio.sudoku.domain.Board;

import java.util.List;

public class StartGameUseCase {
  public Board start(List<int[]> fixedTriples) {
    Board board = new Board();
    for (int[] t : fixedTriples) {
      if (t.length != 3) continue;
      int r = t[0];
      int c = t[1];
      int v = t[2];
      if (inBounds(r) && inBounds(c) && v >= 1 && v <= 9) {
        board.set(r, c, v);
        board.setFixed(r, c, true);
      }
    }
    return board;
  }
  private boolean inBounds(int x) { return x >= 0 && x < 9; }
}
