package br.com.dio.sudoku.usecase;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.service.ClassicSudokuValidator;

public class FinalizeGameUseCase {
  public boolean canFinalize(Board board) { return new ClassicSudokuValidator().isComplete(board); }
}
