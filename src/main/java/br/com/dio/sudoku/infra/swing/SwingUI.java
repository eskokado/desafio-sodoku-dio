package br.com.dio.sudoku.infra.swing;

import br.com.dio.sudoku.domain.Board;
import br.com.dio.sudoku.usecase.PlaceNumberUseCase;
import br.com.dio.sudoku.usecase.RemoveNumberUseCase;
import br.com.dio.sudoku.usecase.CheckStatusUseCase;
import br.com.dio.sudoku.usecase.DemoScenariosUseCase;
import br.com.dio.sudoku.usecase.FinalizeGameUseCase;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class SwingUI {
  private final Board board;
  private final JButton[][] buttons = new JButton[9][9];
  private boolean notesMode = false;
  private JComboBox<Integer> numberBox;
  private final DemoScenariosUseCase demo = new DemoScenariosUseCase();

  public SwingUI(Board board) { this.board = board; }

  public void start() {
    SwingUtilities.invokeLater(() -> {
      JFrame frame = new JFrame("Sudoku");
      frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
      frame.setLayout(new BorderLayout());
      JPanel grid = new JPanel(new GridLayout(9,9));
      for (int r = 0; r < 9; r++) {
        for (int c = 0; c < 9; c++) {
          JButton b = new JButton(label(r, c));
          int rr = r, cc = c;
          b.addActionListener(e -> onCellClick(rr, cc));
          buttons[r][c] = b;
          grid.add(b);
        }
      }
      JPanel controls = new JPanel();
      numberBox = new JComboBox<>(new Integer[]{1,2,3,4,5,6,7,8,9});
      JCheckBox notesToggle = new JCheckBox("Rascunho");
      JButton statusBtn = new JButton("Status");
      JButton finalizeBtn = new JButton("Finalizar");
      JButton demoWinBtn = new JButton("Demo Ganhar");
      JButton demoLoseBtn = new JButton("Demo Perder");
      controls.add(new JLabel("Número:"));
      controls.add(numberBox);
      controls.add(notesToggle);
      controls.add(statusBtn);
      controls.add(finalizeBtn);
      controls.add(demoWinBtn);
      controls.add(demoLoseBtn);
      notesToggle.addActionListener(e -> notesMode = ((JCheckBox)e.getSource()).isSelected());
      statusBtn.addActionListener(this::showStatus);
      finalizeBtn.addActionListener(this::finalizeGame);
      demoWinBtn.addActionListener(e -> { demo.loadWin(board); updateAllLabels(); });
      demoLoseBtn.addActionListener(e -> { demo.loadLose(board); updateAllLabels(); });
      frame.add(grid, BorderLayout.CENTER);
      frame.add(controls, BorderLayout.SOUTH);
      frame.setSize(600, 600);
      frame.setVisible(true);
    });
  }

  private void onCellClick(int r, int c) {
    if (board.isFixed(r, c)) return;
    int value = currentSelectedNumber();
    if (notesMode) {
      var notes = board.cell(r, c).getNotes();
      if (notes.contains(value)) notes.remove(value); else notes.add(value);
      buttons[r][c].setText(label(r, c));
    } else {
      if (value == 0) return;
      boolean ok = new PlaceNumberUseCase().place(board, r, c, value);
      if (!ok) return;
      buttons[r][c].setText(label(r, c));
    }
  }

  private void showStatus(ActionEvent e) {
    CheckStatusUseCase.Status s = new CheckStatusUseCase().check(board);
    JOptionPane.showMessageDialog(null, "Status: " + s.type() + (s.hasErrors() ? " com erro" : ""));
  }

  private void finalizeGame(ActionEvent e) {
    boolean ok = new FinalizeGameUseCase().canFinalize(board);
    JOptionPane.showMessageDialog(null, ok ? "Finalizado com sucesso" : "Faltam números válidos ou há conflitos");
  }

  private int currentSelectedNumber() {
    Object sel = numberBox.getSelectedItem();
    return sel instanceof Integer ? (Integer) sel : 0;
  }

  private String label(int r, int c) {
    int v = board.get(r, c);
    boolean fixed = board.isFixed(r, c);
    if (v != 0) return fixed ? "(" + v + ")" : String.valueOf(v);
    var notes = board.cell(r, c).getNotes();
    if (notes.isEmpty()) return "";
    StringBuilder sb = new StringBuilder();
    for (int i = 1; i <= 9; i++) if (notes.contains(i)) sb.append(i);
    return sb.toString();
  }

  private void updateAllLabels() {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        buttons[r][c].setText(label(r, c));
      }
    }
  }
}
