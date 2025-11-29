package br.com.dio.sudoku.domain;

import java.util.HashSet;
import java.util.Set;

public class Cell {
  private int value;
  private boolean fixed;
  private final Set<Integer> notes = new HashSet<>();

  public int getValue() { return value; }
  public void setValue(int value) { this.value = value; }
  public boolean isFixed() { return fixed; }
  public void setFixed(boolean fixed) { this.fixed = fixed; }
  public Set<Integer> getNotes() { return notes; }
  public void clearNotes() { notes.clear(); }
}
