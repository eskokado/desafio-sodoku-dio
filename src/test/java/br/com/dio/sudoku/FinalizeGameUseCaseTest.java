package br.com.dio.sudoku;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.usecase.FinalizeGameUseCase;
import br.com.dio.sudoku.usecase.DemoScenariosUseCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FinalizeGameUseCaseTest {
  @Test void canFinalizeOnWinScenario() {
    Board b = new Board();
    new DemoScenariosUseCase().loadWin(b);
    assertTrue(new FinalizeGameUseCase().canFinalize(b));
  }

  @Test void cannotFinalizeOnLoseScenario() {
    Board b = new Board();
    new DemoScenariosUseCase().loadLose(b);
    assertFalse(new FinalizeGameUseCase().canFinalize(b));
  }
}
