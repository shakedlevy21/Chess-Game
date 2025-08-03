package Pieces;

import Game.Board;
import Game.Piece;
import Game.Spot;

public class Bishop extends Piece {
    private boolean isWhite = false;

    public Bishop(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean canMove(Board board, Spot start, Spot end) {
        // we can't move the piece to a spot that has a piece of the same colour
        if (end.getPiece().isWhite() == this.isWhite()) {
            return false;
        }
        int x = Math.abs(start.getX() - end.getX());
        int y = Math.abs(start.getY() - end.getY());

        return x == y;
    }

    public String print() {
        if (super.isWhite()) {
            return "♗";
        }
        return "♝";
    }
}
