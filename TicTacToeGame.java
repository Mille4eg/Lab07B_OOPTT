public class TicTacToeGame {
    private boolean xTurn = true;
    private int moves = 0;

    public boolean isXTurn() {
        return xTurn;
    }

    public int getMoves() {
        return moves;
    }

    public void incrementMoves() {
        moves++;
    }

    public void switchPlayer() {
        xTurn = !xTurn;
    }

    public void reset() {
        xTurn = true;
        moves = 0;
    }
}
