package br.com.dio.sudoku.usecase;

import br.com.dio.sudoku.domain.Board;

public class RemoveNumberUseCase {
  public boolean remove(Board board, int row, int col) {
    if (!inBounds(row) || !inBounds(col)) return false;
    if (board.isFixed(row, col)) return false;
    board.set(row, col, 0);
    board.cell(row, col).clearNotes();
    return true;
  }
  private boolean inBounds(int x) { return x >= 0 && x < 9; }
}
