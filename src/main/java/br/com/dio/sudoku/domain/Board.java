package br.com.dio.sudoku.domain;

public class Board {
  private final Cell[][] cells = new Cell[9][9];

  public Board() {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        cells[r][c] = new Cell();
      }
    }
  }

  public Cell cell(int row, int col) { return cells[row][col]; }
  public int get(int row, int col) { return cells[row][col].getValue(); }
  public void set(int row, int col, int value) { cells[row][col].setValue(value); }
  public boolean isFixed(int row, int col) { return cells[row][col].isFixed(); }
  public void setFixed(int row, int col, boolean fixed) { cells[row][col].setFixed(fixed); }
  public void clearUserMoves() {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        Cell cell = cells[r][c];
        if (!cell.isFixed()) {
          cell.setValue(0);
          cell.clearNotes();
        }
      }
    }
  }
}
