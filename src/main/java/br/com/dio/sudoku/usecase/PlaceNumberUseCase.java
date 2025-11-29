package br.com.dio.sudoku.usecase;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.domain.Position;
import br.com.dio.sudoku.service.ClassicSudokuValidator;
import br.com.dio.sudoku.service.SudokuValidator;

public class PlaceNumberUseCase {
  private final SudokuValidator validator = new ClassicSudokuValidator();

  public boolean place(Board board, int row, int col, int value) {
    if (!inBounds(row) || !inBounds(col)) return false;
    if (board.isFixed(row, col)) return false;
    if (board.get(row, col) != 0) return false;
    if (!validator.isValidPlacement(board, new Position(row, col), value)) return false;
    board.set(row, col, value);
    board.cell(row, col).clearNotes();
    return true;
  }

  private boolean inBounds(int x) { return x >= 0 && x < 9; }
}
