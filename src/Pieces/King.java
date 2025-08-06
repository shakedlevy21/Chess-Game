package Pieces;

import Game.Board;
import Game.Piece;
import Game.Spot;

public class King extends Piece {
    private boolean castlingDone = false;

    public King(boolean iswhite) {
        super(iswhite);
    }

    public boolean isCastlingDone()
    {
        return this.castlingDone;
    }

    public void setCastlingDone(boolean castlingDone)
    {
        this.castlingDone = castlingDone;
    }

    @Override
    public boolean canMove(Board board, Spot start, Spot end)
    {
        if (end == null) {
            System.out.println("end is null");
            return false;
        }
        // we can't move the piece to a Spot that has a piece of the same color
        if (end.getPiece() != null && end.getPiece().isWhite() == this.isWhite()) {
            System.out.println("can't move" + start.getPiece() + end.getPiece());
            return false;
        }

        int x = Math.abs(start.getX() - end.getX());
        int y = Math.abs(start.getY() - end.getY());
        System.out.println("x: " + x + ", y: " + y);
        if (x <= 1 && y <= 1 && (x + y != 0)) {
            return true;
        }

        return this.isValidCastling(board, start, end);
    }

    private boolean isValidCastling(Board board, Spot start, Spot end)
    {
        if (this.isCastlingDone()) {
            return false;
        }
        return false;
        // Logic for returning true or false
    }

    public boolean isCastlingMove(Spot start, Spot end)
    {
        // check if the starting and ending position are correct
        return false;
    }

    public String print() {
        if (super.isWhite()) {
            return "♔";
        }
        return "♚";
    }
}
