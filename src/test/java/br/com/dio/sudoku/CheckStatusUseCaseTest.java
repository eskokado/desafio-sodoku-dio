package br.com.dio.sudoku;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.usecase.CheckStatusUseCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CheckStatusUseCaseTest {
  @Test void statusNotStarted() {
    Board b = new Board();
    var s = new CheckStatusUseCase().check(b);
    assertEquals(CheckStatusUseCase.StatusType.NAO_INICIADO, s.type());
    assertFalse(s.hasErrors());
  }

  @Test void statusIncompleteNoErrors() {
    Board b = new Board();
    b.set(0,0,5);
    var s = new CheckStatusUseCase().check(b);
    assertEquals(CheckStatusUseCase.StatusType.INCOMPLETO, s.type());
    assertFalse(s.hasErrors());
  }

  @Test void statusIncompleteWithErrors() {
    Board b = new Board();
    b.set(0,0,5);
    b.set(0,1,5);
    var s = new CheckStatusUseCase().check(b);
    assertEquals(CheckStatusUseCase.StatusType.INCOMPLETO, s.type());
    assertTrue(s.hasErrors());
  }

  @Test void statusCompleteValid() {
    Board b = new Board();
    int[][] grid = {
      {5,3,4,6,7,8,9,1,2},
      {6,7,2,1,9,5,3,4,8},
      {1,9,8,3,4,2,5,6,7},
      {8,5,9,7,6,1,4,2,3},
      {4,2,6,8,5,3,7,9,1},
      {7,1,3,9,2,4,8,5,6},
      {9,6,1,5,3,7,2,8,4},
      {2,8,7,4,1,9,6,3,5},
      {3,4,5,2,8,6,1,7,9}
    };
    for (int r = 0; r < 9; r++) for (int c = 0; c < 9; c++) b.set(r,c,grid[r][c]);
    var s = new CheckStatusUseCase().check(b);
    assertEquals(CheckStatusUseCase.StatusType.COMPLETO, s.type());
    assertFalse(s.hasErrors());
  }
}
