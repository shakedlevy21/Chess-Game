package Game;
import Pieces.*;

public class Board {
    private Spot[][] board = new Spot[8][8];

    public Board() {
        resetBoard();
    }
    public Spot getBox(int x, int y) throws Exception {

        if (x < 0 || x > 7 || y < 0 || y > 7) {
            throw new Exception("Index out of bound");
        }

        return board[x][y];
    }

    public void resetBoard()
    {
        // initialize white pieces
        board[0][0] = new Spot(0, 0, new Rook(true));
        board[0][1] = new Spot(0, 1, new Knight(true));
        board[0][2] = new Spot(0, 2, new Bishop(true));
        board[0][3] = new Spot(0, 3, new Queen(true));
        board[0][4] = new Spot(0, 4, new King(true));
        board[0][5] = new Spot(0, 5, new Bishop(true));
        board[0][6] = new Spot(0, 6, new Knight(true));
        board[0][7] = new Spot(0, 7, new Rook(true));
        //pawns
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Spot(1, 0, new Pawn(true));
        }
        // initialize black pieces
        board[7][0] = new Spot(7, 0, new Rook(false));
        board[7][1] = new Spot(7, 1, new Knight(false));
        board[7][2] = new Spot(7, 2, new Bishop(false));
        board[7][3] = new Spot(7, 3, new Queen(false));
        board[7][4] = new Spot(7, 4, new King(false));
        board[7][5] = new Spot(7, 5, new Bishop(false));
        board[7][6] = new Spot(7, 6, new Knight(false));
        board[7][7] = new Spot(7, 7, new Rook(false));
        //pawns
        for (int i = 0; i < 8; i++) {
            board[6][i] = new Spot(1, 0, new Pawn(false));
        }

        // initialize remaining boxes without pieces
        for (int i = 2; i < 6; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = new Spot(i, j, null);
            }
        }
    }
}
