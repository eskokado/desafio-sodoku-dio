package br.com.dio.sudoku;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.service.ClassicSudokuValidator;
import br.com.dio.sudoku.domain.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClassicSudokuValidatorExtraTest {
  @Test void subgridConflictDetected() {
    Board b = new Board();
    b.set(1,1,2);
    assertFalse(new ClassicSudokuValidator().isValidPlacement(b, new Position(2,2), 2));
  }
}
