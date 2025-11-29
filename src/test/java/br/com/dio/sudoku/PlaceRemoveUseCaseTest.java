package br.com.dio.sudoku;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.usecase.PlaceNumberUseCase;
import br.com.dio.sudoku.usecase.RemoveNumberUseCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlaceRemoveUseCaseTest {
  @Test void placeValidNumberOnEmptyCell() {
    Board b = new Board();
    boolean ok = new PlaceNumberUseCase().place(b, 0, 2, 5);
    assertTrue(ok);
    assertEquals(5, b.get(0,2));
  }

  @Test void cannotPlaceOnFixedOrOccupied() {
    Board b = new Board();
    b.set(0,0,5); b.setFixed(0,0,true);
    assertFalse(new PlaceNumberUseCase().place(b,0,0,5));
    b.set(0,2,4);
    assertFalse(new PlaceNumberUseCase().place(b,0,2,5));
  }

  @Test void cannotPlaceOutOfBounds() {
    Board b = new Board();
    assertFalse(new PlaceNumberUseCase().place(b,9,0,5));
    assertFalse(new PlaceNumberUseCase().place(b,0,9,5));
  }

  @Test void removeNonFixedThenPlaceAgain() {
    Board b = new Board();
    new PlaceNumberUseCase().place(b,1,1,7);
    assertEquals(7,b.get(1,1));
    assertTrue(new RemoveNumberUseCase().remove(b,1,1));
    assertEquals(0,b.get(1,1));
    assertTrue(new PlaceNumberUseCase().place(b,1,1,8));
    assertEquals(8,b.get(1,1));
  }

  @Test void rowConflictBlocksPlacement() {
    Board b = new Board();
    b.set(0,0,5); b.setFixed(0,0,true);
    assertFalse(new PlaceNumberUseCase().place(b,0,2,5));
  }
}
