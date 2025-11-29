package br.com.dio.sudoku.service;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.domain.Position;

public class ClassicSudokuValidator implements SudokuValidator {
  @Override public boolean isValidPlacement(Board board, Position pos, int value) {
    if (value < 1 || value > 9) return false;
    int r = pos.row();
    int c = pos.col();
    for (int i = 0; i < 9; i++) {
      if (i != c && board.get(r, i) == value) return false;
      if (i != r && board.get(i, c) == value) return false;
    }
    int br = (r / 3) * 3;
    int bc = (c / 3) * 3;
    for (int rr = br; rr < br + 3; rr++) {
      for (int cc = bc; cc < bc + 3; cc++) {
        if ((rr != r || cc != c) && board.get(rr, cc) == value) return false;
      }
    }
    return true;
  }

  @Override public boolean hasErrors(Board board) {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        int v = board.get(r, c);
        if (v == 0) continue;
        if (!isValidPlacementIgnoringSelf(board, r, c, v)) return true;
      }
    }
    return false;
  }

    private boolean isValidPlacementIgnoringSelf(Board board, int r, int c, int value) {
      for (int i = 0; i < 9; i++) {
        if (i != c && board.get(r, i) == value) return false;
        if (i != r && board.get(i, c) == value) return false;
      }
      int br = (r / 3) * 3;
      int bc = (c / 3) * 3;
      for (int rr = br; rr < br + 3; rr++) {
        for (int cc = bc; cc < bc + 3; cc++) {
          if ((rr != r || cc != c) && board.get(rr, cc) == value) return false;
        }
      }
      return true;
    }

  @Override public boolean isComplete(Board board) {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        int v = board.get(r, c);
        if (v < 1 || v > 9) return false;
      }
    }
    return !hasErrors(board);
  }
}
