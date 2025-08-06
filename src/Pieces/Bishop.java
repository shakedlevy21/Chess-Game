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
        // cannot capture own piece
        if (end.getPiece() != null && end.getPiece().isWhite() == this.isWhite()) {
            return false;
        }

        int startX = start.getX();
        int startY = start.getY();
        int endX = end.getX();
        int endY = end.getY();

        int dx = Math.abs(startX - endX);
        int dy = Math.abs(startY - endY);

        // bishops move diagonally
        if (dx != dy) {
            return false;
        }

        // determine direction of movement
        int stepX = (endX - startX) > 0 ? 1 : -1;
        int stepY = (endY - startY) > 0 ? 1 : -1;

        // check all intermediate squares
        int x = startX + stepX;
        int y = startY + stepY;
        while (x != endX && y != endY) {
            try {
                if (board.getBox(x, y).getPiece() != null) {
                    return false; // piece is blocking
                }
                x += stepX;
                y += stepY;
            } catch (Exception e) {
                return false;
            }

        }

        return true;
    }

    public String print() {
        if (super.isWhite()) {
            return "♗";
        }
        return "♝";
    }
}
