package Pieces;

import Game.Board;
import Game.Piece;
import Game.Spot;

public class Pawn extends Piece {
    public Pawn(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public boolean canMove(Board board, Spot start, Spot end) throws Exception {
        // cannot capture own piece
        if (end.getPiece() != null && end.getPiece().isWhite() == this.isWhite()) {
            return false;
        }

        int startX = start.getX(); // vertical
        int startY = start.getY(); // horizontal
        int endX = end.getX();
        int endY = end.getY();

        int direction = this.isWhite() ? -1 : 1; // White up (-1), Black down (+1)

        // 1. Move forward by 1
        System.out.println("endY == startY: ");
        System.out.println(endY == startY);
        System.out.println("endX == startX + direction ");
        System.out.println(endX == startX + direction);
        System.out.println("end.getPiece() == null ");
        System.out.println(end.getPiece() == null);
        if (endY == startY && endX == startX + direction && end.getPiece() == null) {
            return true;
        }

        // 2. Move forward by 2 (only from starting row)
        if (this.isWhite() && startX == 6 && endY == startY && endX == 4
                && board.getBox(5, startY).getPiece() == null && end.getPiece() == null) {
            return true;
        }
        if (!this.isWhite() && startX == 1 && endY == startY && endX == 3
                && board.getBox(2, startY).getPiece() == null && end.getPiece() == null) {
            return true;
        }

        // 3. Capture diagonally
        if (Math.abs(endY - startY) == 1 && endX == startX + direction
                && end.getPiece() != null && end.getPiece().isWhite() != this.isWhite()) {
            return true;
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
