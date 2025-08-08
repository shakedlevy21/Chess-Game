package Test;

import Game.Board;
import Game.Spot;
import Pieces.King;
import Pieces.Rook;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class KingTest {

    @Test
    public void testKingSideCastling() {
        Board board = new Board();
        King king = new King(true);
        Rook rook = new Rook(true);

        // Place king and rook in their initial positions
        try {
            board.getBox(4, 0).setPiece(king);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            board.getBox(7, 0).setPiece(rook);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Ensure no pieces between king and rook
        try {
            board.getBox(5, 0).setPiece(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            board.getBox(6, 0).setPiece(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Spot start = null;
        try {
            start = board.getBox(4, 0);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Spot end = null;
        try {
            end = board.getBox(6, 0);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Test castling move
        assertTrue(king.canMove(board, start, end), "King-side castling should be valid");
    }

    @Test
    public void testQueenSideCastling() {
        Board board = new Board();
        King king = new King(true);
        Rook rook = new Rook(true);

        // Place king and rook in their initial positions
        try {
            board.getBox(4, 0).setPiece(king);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            board.getBox(0, 0).setPiece(rook);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Ensure no pieces between king and rook
        try {
            board.getBox(1, 0).setPiece(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            board.getBox(2, 0).setPiece(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            board.getBox(3, 0).setPiece(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Spot start = null;
        try {
            start = board.getBox(4, 0);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Spot end = null;
        try {
            end = board.getBox(2, 0);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Test castling move
        assertTrue(king.canMove(board, start, end), "Queen-side castling should be valid");
    }

    @Test
    public void testInvalidCastlingDueToCheck() {
        Board board = new Board();
        King king = new King(true);
        Rook rook = new Rook(true);
        Rook opponentRook = new Rook(false);

        // Place king and rook in their initial positions
        try {
            board.getBox(4, 0).setPiece(king);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            board.getBox(7, 0).setPiece(rook);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Place opponent rook attacking the king's path
        try {
            board.getBox(5, 1).setPiece(opponentRook);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Spot start = null;
        try {
            start = board.getBox(4, 0);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Spot end = null;
        try {
            end = board.getBox(6, 0);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Test castling move
        assertFalse(king.canMove(board, start, end), "Castling should be invalid due to check");
    }
}