package br.com.dio.sudoku.usecase;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.service.ClassicSudokuValidator;

public class CheckStatusUseCase {
  public Status check(Board board) {
    boolean any = false;
    boolean anyEmpty = false;
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        int v = board.get(r, c);
        if (v != 0) any = true;
        if (v == 0) anyEmpty = true;
      }
    }
    boolean hasErrors = new ClassicSudokuValidator().hasErrors(board);
    if (!any) return new Status(StatusType.NAO_INICIADO, hasErrors);
    if (anyEmpty) return new Status(StatusType.INCOMPLETO, hasErrors);
    return new Status(StatusType.COMPLETO, hasErrors);
  }

  public enum StatusType { NAO_INICIADO, INCOMPLETO, COMPLETO }

  public static class Status {
    private final StatusType type;
    private final boolean hasErrors;
    public Status(StatusType type, boolean hasErrors) {
      this.type = type;
      this.hasErrors = hasErrors;
    }
    public StatusType type() { return type; }
    public boolean hasErrors() { return hasErrors; }
  }
}
