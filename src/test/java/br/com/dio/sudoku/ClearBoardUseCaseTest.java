package br.com.dio.sudoku;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.usecase.ClearBoardUseCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClearBoardUseCaseTest {
  @Test void clearRemovesUserMovesAndNotesKeepsFixed() {
    Board b = new Board();
    b.set(0,0,5); b.setFixed(0,0,true);
    b.set(0,2,7);
    b.cell(0,2).getNotes().add(1);
    b.cell(0,2).getNotes().add(9);
    new ClearBoardUseCase().clear(b);
    assertEquals(5, b.get(0,0));
    assertEquals(0, b.get(0,2));
    assertTrue(b.cell(0,2).getNotes().isEmpty());
  }
}
