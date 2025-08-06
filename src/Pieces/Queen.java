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
        // can't capture own piece
        if (end.getPiece() != null && end.getPiece().isWhite() == this.isWhite()) {
            return false;
        }

        int startX = start.getX();
        int startY = start.getY();
        int endX = end.getX();
        int endY = end.getY();

        int dx = endX - startX;
        int dy = endY - startY;

        // Determine movement type
        boolean isDiagonal = Math.abs(dx) == Math.abs(dy);
        boolean isStraight = (dx == 0 || dy == 0);

        if (!isDiagonal && !isStraight) {
            return false; // Not a valid queen move
        }

        // Determine step direction
        int stepX = Integer.compare(dx, 0); // -1, 0, or 1
        int stepY = Integer.compare(dy, 0); // -1, 0, or 1

        // Check all squares between start and end
        int x = startX + stepX;
        int y = startY + stepY;

        while (x != endX || y != endY) {
            try {
                if (board.getBox(x, y).getPiece() != null) {
                    return false; // blocked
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
            return "♕";
        }
        return "♛";
    }
}
