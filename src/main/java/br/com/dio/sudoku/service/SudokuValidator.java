package br.com.dio.sudoku.service;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.domain.Position;

public interface SudokuValidator {
  boolean isValidPlacement(Board board, Position pos, int value);
  boolean hasErrors(Board board);
  boolean isComplete(Board board);
}
