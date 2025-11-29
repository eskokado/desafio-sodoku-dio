package br.com.dio.sudoku.usecase;

import br.com.dio.sudoku.domain.Board;

public class ClearBoardUseCase {
  public void clear(Board board) { board.clearUserMoves(); }
}
