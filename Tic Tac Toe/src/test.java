import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.*;
import java.awt.*;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class test extends JPanel {
    private static final long serialVersionUID = 1L;
    static char playerSign = 'x';
    static int totalCells = 9;
    static int rows = 3;
    static int columns = 3;
    JButton[] jButtons = new JButton[totalCells];

    public test() {
        GridLayout tictactoelayout = new GridLayout(rows, columns);
        setLayout(tictactoelayout);

        createButtons();

    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setFont(new Font("Gabriola", Font.PLAIN, 30));
        g.setColor(Color.WHITE);
        if (playerSign == 'x') {
            g.setColor(Color.RED);
        } else if (playerSign == 'o') {
            g.setColor(Color.CYAN);
        }
        g.fillRect(0, 0, jButtons.length, jButtons.length);
    }

    public void createButtons() {
        for (int i = 0; i <= 8; i++) {
            jButtons[i] = new JButton();

            jButtons[i].setText("");
            jButtons[i].setBackground(Color.BLACK);
            // jButtons[i].setActionCommand(TOOL_TIP_TEXT_KEY);
            jButtons[i].addActionListener(e -> {
                JButton clickedBtn = (JButton) e.getSource();
                clickedBtn.setText(String.valueOf(""));
                clickedBtn.setActionCommand(String.valueOf(playerSign));
                if (playerSign == 'x') {
                    Icon icon = new ImageIcon(
                            "D:\\Panav\\Programming\\Java\\Tic Tac Toe\\lib\\Cross-removebg-preview cropped.png");
                    clickedBtn.setIcon(icon);
                } else if (playerSign == 'o') {
                    Icon icon = new ImageIcon(
                            "D:\\Panav\\Programming\\Java\\Tic Tac Toe\\lib\\Circle-removebg-preview-cropped.png");
                    clickedBtn.setIcon(icon);
                }
                clickedBtn.setEnabled(false);
                if (playerSign == 'x')
                    playerSign = 'o';
                else
                    playerSign = 'x';
                showWinner();
                repaint();
            });
            add(jButtons[i]);

        }
    }

    public void showWinner() {
        if (checkForWinner()) {
            if (playerSign == 'x')
                playerSign = 'o';
            else
                playerSign = 'x';

            JOptionPane jOptionPane = new JOptionPane();
            int dialog = JOptionPane.showConfirmDialog(jOptionPane,
                    "Game Over. " + "The winner is " + playerSign + "  ",
                    "Result", JOptionPane.DEFAULT_OPTION);

            if (dialog == JOptionPane.OK_OPTION) {
                System.exit(0);
            }
        } else if (checkIfMatchDraw()) {
            JOptionPane jOptionPane = new JOptionPane();
            int dialog = JOptionPane.showConfirmDialog(jOptionPane, "Game Draw", "Result",
                    JOptionPane.DEFAULT_OPTION);

            if (dialog == JOptionPane.OK_OPTION)
                System.exit(0);
        }
    }

    public boolean checkIfMatchDraw() {
        boolean gridsFull = true;
        for (int i = 0; i < totalCells; i++) {
            if (jButtons[i].getActionCommand().equals(""))
                gridsFull = false;
        }
        return gridsFull;
    }

    public boolean checkForWinner() {
        return checkAllRows() || checkAllColums() || checkTheDiagonals();
    }

    public boolean checkAllRows() {
        int i = 0;
        for (int j = 0; j < 3; j++) {
            if (jButtons[i].getActionCommand().equals(jButtons[i + 1].getActionCommand())
                    && jButtons[i].getActionCommand().equals(jButtons[i + 2].getActionCommand())
                    && !jButtons[i].getActionCommand().equals("")) {
                return true;
            }
            i = i + 3;
        }
        return false;
    }

    public boolean checkAllColums() {
        int i = 0;
        for (int j = 0; j < 3; j++) {
            if (jButtons[i].getActionCommand().equals(jButtons[i + 3].getActionCommand())
                    && jButtons[i].getActionCommand().equals(jButtons[i + 6].getActionCommand())
                    && !jButtons[i].getActionCommand().equals("")) {
                return true;
            }
            i++;
        }
        return false;

    }

    public boolean checkTheDiagonals() {
        boolean out = false;
        if (jButtons[0].getActionCommand().equals(jButtons[4].getActionCommand())
                && jButtons[4].getActionCommand().equals(jButtons[8].getActionCommand())
                && !jButtons[0].getActionCommand().equals("")) {
            out = true;
        } else if (jButtons[2].getActionCommand().equals(jButtons[4].getActionCommand())
                && jButtons[4].getActionCommand().equals(jButtons[6].getActionCommand())
                && !jButtons[2].getActionCommand().equals("")) {
            out = true;
        }
        return out;
    }

    public static void main(String[] args) {
        JFrame jframe = new JFrame("Tic Tac Toe Game");

        jframe.getContentPane().add(new test());
        jframe.setBounds(500, 500, 600, 550);
        jframe.setVisible(true);
        jframe.setLocationRelativeTo(null);

    }
}
