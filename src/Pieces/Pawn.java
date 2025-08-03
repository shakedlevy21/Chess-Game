package Pieces;

import Game.Board;
import Game.Piece;
import Game.Spot;

public class Pawn extends Piece {
    private boolean isWhite = false;

    public Pawn(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean canMove(Board board, Spot start, Spot end) throws Exception {
        // we can't move the piece to a spot that has a piece of the same colour
        if (end.getPiece().isWhite() == this.isWhite()) {
            return false;
        }
        //assuming that the white is topside
        if (isWhite) { // white piece
            Spot downspot = board.getBox(start.getX(), start.getY() + 1);
            Spot downrightspot = board.getBox(start.getX() + 1, start.getY() + 1);
            Spot downleftspot = board.getBox(start.getX() - 1, start.getY() + 1);
            if (downspot.getPiece() == null
                    //check diagonals for a different colored piece
                    || (downrightspot.getPiece() != null && downrightspot.getPiece().isWhite() != this.isWhite())
                    || (downleftspot.getPiece() != null && downleftspot.getPiece().isWhite() != this.isWhite())) {
                return true;
            }
        } else { //black piece
            Spot upspot = board.getBox(start.getX(), start.getY() - 1);
            Spot uprightspot = board.getBox(start.getX() + 1, start.getY() - 1);
            Spot upleftspot = board.getBox(start.getX() - 1, start.getY() - 1);
            if (upspot.getPiece() == null
            || (uprightspot.getPiece() != null && uprightspot.getPiece().isWhite() != this.isWhite())
            || (upleftspot.getPiece() != null && upleftspot.getPiece().isWhite() != this.isWhite())) {
                return true;
            }
        }
        return false;
    }

    public String print() {
        if (super.isWhite()) {
            return "♙";
        }
        return "♟";
    }
}
