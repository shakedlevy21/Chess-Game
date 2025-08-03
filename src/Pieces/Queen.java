package Pieces;

import Game.Piece;
import Game.Spot;
import Game.Board;

public class Queen extends Piece {
    private boolean isWhite = false;

    public Queen(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean canMove(Board board, Spot start, Spot end) {
        // we can't move the piece to a spot that has a piece of the same colour
        if (end.getPiece().isWhite() == this.isWhite()) {
            return false;
        }
        //space around the queen
        int x = Math.abs(start.getX() - end.getX());
        int y = Math.abs(start.getY() - end.getY());
        //diagonal
        return x + y == 1 || x == y || x == 0 & y != 0 || y == 0;
    }
    public String print() {
        if (super.isWhite()) {
            return "♕";
        }
        return "♛";
    }
}
