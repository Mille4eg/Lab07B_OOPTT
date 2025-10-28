import javax.swing.*;
import java.awt.*;

public class TicTacToeFrame extends JFrame {
    private JButton[][] board;
    private JButton quitButton;
    private TicTacToeGame game = new TicTacToeGame();

    public TicTacToeFrame() {
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);

        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        board = new JButton[3][3];

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                JButton button = new JButton("");
                button.setFont(new Font("SansSerif", Font.BOLD, 48));
                int r = row;
                int c = col;
                button.addActionListener(e -> handleMove(button, r, c));
                board[row][col] = button;
                boardPanel.add(button);
            }
        }

        quitButton = new JButton("Quit (Boom!)");
        quitButton.setFont(new Font("SansSerif", Font.PLAIN, 18));
        quitButton.addActionListener(e -> explodeAndQuit());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(quitButton);

        setLayout(new BorderLayout());
        add(boardPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void handleMove(JButton button, int row, int col) {
        if (!button.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "That square is already taken!");
            return;
        }

        button.setText(game.isXTurn() ? "X" : "O");
        game.incrementMoves();

        if (checkWin()) {
            JOptionPane.showMessageDialog(this, (game.isXTurn() ? "X" : "O") + " has dominated the enemy!");
            promptPlayAgain();
            return;
        }

        if (game.getMoves() == 9) {
            JOptionPane.showMessageDialog(this, "The field is consumed.");
            promptPlayAgain();
            return;
        }

        if (game.getMoves() >= 7 && !checkAnyPossibleWin()) {
            JOptionPane.showMessageDialog(this, "Aww dang it.");
            promptPlayAgain();
            return;
        }

        game.switchPlayer();
    }

    private boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (!board[i][0].getText().equals("") &&
                    board[i][0].getText().equals(board[i][1].getText()) &&
                    board[i][0].getText().equals(board[i][2].getText()))
                return true;

            if (!board[0][i].getText().equals("") &&
                    board[0][i].getText().equals(board[1][i].getText()) &&
                    board[0][i].getText().equals(board[2][i].getText()))
                return true;
        }

        if (!board[0][0].getText().equals("") &&
                board[0][0].getText().equals(board[1][1].getText()) &&
                board[0][0].getText().equals(board[2][2].getText()))
            return true;

        if (!board[0][2].getText().equals("") &&
                board[0][2].getText().equals(board[1][1].getText()) &&
                board[0][2].getText().equals(board[2][0].getText()))
            return true;

        return false;
    }

    private boolean checkAnyPossibleWin() {
        for (int i = 0; i < 3; i++) {
            if (canLineStillWin(board[i][0], board[i][1], board[i][2]))
                return true;
            if (canLineStillWin(board[0][i], board[1][i], board[2][i]))
                return true;
        }

        if (canLineStillWin(board[0][0], board[1][1], board[2][2]))
            return true;
        if (canLineStillWin(board[0][2], board[1][1], board[2][0]))
            return true;

        return false;
    }

    private boolean canLineStillWin(JButton a, JButton b, JButton c) {
        String t1 = a.getText(), t2 = b.getText(), t3 = c.getText();
        if (t1.equals("") || t2.equals("") || t3.equals(""))
            return true;
        return t1.equals(t2) && t2.equals(t3);
    }

    private void resetBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col].setText("");
            }
        }
        game.reset();
    }

    private void promptPlayAgain() {
        int choice = JOptionPane.showConfirmDialog(this, "Play again?", "Tic Tac Toe", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            resetBoard();
        } else {
            explodeAndQuit();
        }
    }

    private void explodeAndQuit() {
        getContentPane().removeAll();
        JLabel boom = new JLabel(new ImageIcon("BOOM.gif"));
        boom.setHorizontalAlignment(JLabel.CENTER);
        add(boom, BorderLayout.CENTER);
        revalidate();
        repaint();
        new javax.swing.Timer(850, e -> System.exit(0)).start();
    }
}
