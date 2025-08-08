package Game;
import Game.Players.*;
import Pieces.*;

import java.util.ArrayList;
import java.util.List;


public class Game {
    private Player[] players = new Player[2];
    private Board board = new Board();
    private Player currentTurn;
    private GameStatus status;
    private List<Move> movesPlayed = new ArrayList<>();

    public void initialize(Player p1, Player p2)
    {
        players[0] = p1;
        players[1] = p2;

        board.resetBoard();

        if (p1.isWhiteSide()) {
            this.currentTurn = p1;
        }
        else {
            this.currentTurn = p2;
        }

        movesPlayed.clear();
    }

    public boolean isEnd()
    {
        return this.getStatus() != GameStatus.ACTIVE;
    }

    public GameStatus getStatus()
    {
        return this.status;
    }

    public void setStatus(GameStatus status)
    {
        this.status = status;
    }

    public boolean playerMove(Player player, int startX, int startY, int endX, int endY) throws Exception {
        Spot startBox = board.getBox(startX, startY);
        Spot endBox = board.getBox(endX, endY);
        Move move = new Move(player, startBox, endBox);
        return this.makeMove(move, player);
    }

    public boolean playerMove(Spot startBox, Spot endBox) throws Exception {
        Move move = new Move(this.currentTurn, startBox, endBox);
        return this.makeMove(move, this.currentTurn);
    }

    public boolean makeMove(Move move, Player player) throws Exception {
        Piece sourcePiece = move.getStart().getPiece();
        if (sourcePiece == null) {
            return false;
        }
        //check if valid player
        if (player != currentTurn) {
            return false;
        }
        //check if piece color does not match the player
        if (sourcePiece.isWhite() != player.isWhiteSide()) {
            System.out.println("is white side" + sourcePiece.isWhite());
            System.out.println("player white side" + player.isWhiteSide());
            return false;
        }//is valid move
        if (!sourcePiece.canMove(board, move.getStart(), move.getEnd())) {
            return false;
        }
        //check for piece kill
        Piece destPiece = move.getEnd().getPiece();//////////////////////////////
        if (destPiece != null) {
            destPiece.setDead(true);
            move.setPieceDead(destPiece);
        }

        if (sourcePiece != null && sourcePiece instanceof King
                && ((King) sourcePiece).isCastlingMove(move.getStart(), move.getEnd())) {
            move.setCastlingMove(true);
        }

        // store the move
        movesPlayed.add(move);
        // move piece from the start box to end box
        move.getEnd().setPiece(move.getStart().getPiece());
        move.getStart().setPiece(null);
        if (destPiece != null && destPiece instanceof King) {
            if (player.isWhiteSide()) {
                this.setStatus(GameStatus.WHITE_WIN);
            }
            else {
                this.setStatus(GameStatus.BLACK_WIN);
            }
        }
        // set the current turn to the other player
        if (this.currentTurn == players[0]) {
            this.currentTurn = players[1];
        }
        else {
            this.currentTurn = players[0];
        }
        return true;
    }

    public Board getBoard() {
        return this.board;
    }

    public Player getCurrentTurn() {
        return this.currentTurn;
    }

    public List<Spot> getMovesAvaliable(Spot start) {
        List<Spot> movesAvaliable = new ArrayList<>();
        for (Spot spot: getBoard()) {
            boolean s = false;
            try {
                s = start.getPiece().canMove(getBoard(), start, spot);
            } catch (Exception e) {
                System.out.println("error out of bounds");
            }
            System.out.println(spot.getX() + " " + spot.getY());
            if (s) {
                movesAvaliable.add(spot);
            }
        }
        return movesAvaliable;
    }

    public void print() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Spot s = null;
                Piece p = null;
                try {
                    s = getBoard().getBox(i, j);
                    p = this.getBoard().getBox(i, j).getPiece();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                String symbol = (p == null) ? " " : p.print();
                //System.out.printf("| %-2s", symbol);
                System.out.printf("| " + s.getX() + " " + s.getY() + symbol);
            }
            System.out.println("|"); // close row
            System.out.println("---------------------------------");
        }
    }

    private Spot findKingSpot(Player player) throws Exception {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Spot spot = board.getBox(i, j);
                Piece p = spot.getPiece();
                if (p instanceof King && p.isWhite() == player.isWhiteSide()) {
                    return spot;
                }
            }
        }
        throw new Exception("King not found");
    }

    private boolean getCheckStatus(Player player) {
        Spot kingSpot = null;
        try {
            kingSpot = findKingSpot(player);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Spot attackerSpot = null;
                try {
                    attackerSpot = board.getBox(i, j);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                Piece attacker = attackerSpot.getPiece();
                if (attacker != null && attacker.isWhite() != player.isWhiteSide()) {
                    try {
                        if (attacker.canMove(board, attackerSpot, kingSpot)) {
                            return true;
                        }
                    } catch (Exception ignored) {}
                }
            }
        }
        return false;
    }

    public List<Spot> getAllSpotsOfPlayer(Player player) {
        List<Spot> spots = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                try {
                    Spot spot = board.getBox(i, j);
                    if (spot.getPiece() != null && spot.getPiece().isWhite() == player.isWhiteSide()) {
                        spots.add(spot);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return spots;
    }

    public boolean isCheck(Player player) throws Exception {
        Spot kingSpot = findKingSpot(player);
        Player opponent = (player == players[0]) ? players[1] : players[0];

        for (Spot spot : getAllSpotsOfPlayer(opponent)) {
            Piece piece = spot.getPiece();
            if (piece != null && piece.canMove(board, spot, kingSpot)) {
                return true;
            }
        }
        return false;
    }

    public boolean isCheckmate(Player player) {
        try {
            if (!isCheck(player)) return false;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // Try all pieces of this player and check if at least one legal move exists to escape check
        for (Spot spot : getAllSpotsOfPlayer(player)) {
            List<Spot> legalMoves = getMovesAvaliable(spot);
            for (Spot target : legalMoves) {
                // Simulate move
                Move move = new Move(player, spot, target);
                Piece captured = target.getPiece();
                Piece moving = spot.getPiece();

                target.setPiece(moving);
                spot.setPiece(null);

                boolean stillInCheck = false;
                try {
                    stillInCheck = isCheck(player);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                // Undo move
                spot.setPiece(moving);
                target.setPiece(captured);

                if (!stillInCheck) {
                    return false; // There is at least one legal escape
                }
            }
        }

        return true;
    }

    public Player[] getPlayers() {
        return players;
    }

    public Player getOpponent(Player player) {
        return players[0] == player ? players[1] : players[0];
    }
}
