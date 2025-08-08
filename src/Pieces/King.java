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

    private boolean isValidCastling(Board board, Spot start, Spot end) {
        if (this.isCastlingDone() || this.hasMoved()) return false;

        int startX = start.getX();
        int startY = start.getY();
        int endX = end.getX();
        int endY = end.getY();

        // King must stay in the same row
        if (startY != endY) return false;

        // King-side castling
        if (endX == startX + 2) {
            // Check rook at (startX+3, startY)
            Spot rookSpot = null;
            try {
                rookSpot = board.getBox(startX + 3, startY);
            } catch (Exception e) {
                return false; // Out of bounds
            }
            Piece rook = rookSpot.getPiece();
            if (!(rook instanceof Rook) || rook.hasMoved()) return false;

            // Check spaces between king and rook are empty
            for (int x = startX + 1; x < startX + 3; x++) {
                try {
                    if (board.getBox(x, startY).getPiece() != null) return false;
                } catch (Exception e) {
                    return false; // Out of bounds
                }

                // TODO: Check king is not in check, and does not pass through check
                return true;
            }
        }

        // Queen-side castling
        if (endX == startX - 2) {
            // Check rook at (startX-4, startY)
            Spot rookSpot = null;
            try {
                rookSpot = board.getBox(startX - 4, startY);
            } catch (Exception e) {
                return false; // Out of bounds
            }
            Piece rook = rookSpot.getPiece();
            if (rook == null || !(rook instanceof Rook) || rook.hasMoved()) return false;

            // Check spaces between king and rook are empty
            for (int x = startX - 1; x > startX - 4; x--) {
                try {
                if (board.getBox(x, startY).getPiece() != null) return false;
                } catch (Exception e) {
                    return false; // Out of bounds
                }
            }

            // TODO: Check king is not in check, and does not pass through check
            return true;
        }

        return false;
    }

    public boolean isCastlingMove(Spot start, Spot end) {
        int x = Math.abs(start.getX() - end.getX());
        int y = Math.abs(start.getY() - end.getY());
        return (x == 2 && y == 0);
    }


    public String print() {
        if (super.isWhite()) {
            return "♔";
        }
        return "♚";
    }
}
