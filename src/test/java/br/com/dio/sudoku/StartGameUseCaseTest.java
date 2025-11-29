package br.com.dio.sudoku;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.usecase.StartGameUseCase;
import br.com.dio.sudoku.usecase.RemoveNumberUseCase;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StartGameUseCaseTest {
  @Test void fixedNumbersAreLoadedAndProtected() {
    Board b = new StartGameUseCase().start(List.of(new int[]{0,0,5}, new int[]{0,1,3}));
    assertEquals(5, b.get(0,0));
    assertTrue(b.isFixed(0,0));
    assertEquals(3, b.get(0,1));
    assertTrue(b.isFixed(0,1));
    boolean removed = new RemoveNumberUseCase().remove(b,0,0);
    assertFalse(removed);
    assertEquals(5, b.get(0,0));
  }
}
