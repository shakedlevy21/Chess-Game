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
        System.out.println("faise 1");
        //check if valid player
        if (player != currentTurn) {
            return false;
        }
        System.out.println("faise 2");
        //check if piece color does not match the player
        if (sourcePiece.isWhite() != player.isWhiteSide()) {
            System.out.println("is white side" + sourcePiece.isWhite());
            System.out.println("player white side" + player.isWhiteSide());
            return false;
        }
        System.out.println("faise 3");
        //is valid move
        if (!sourcePiece.canMove(board, move.getStart(), move.getEnd())) {
            return false;
        }
        System.out.println("faise 4");
        //check for piece kill
        Piece destPiece = move.getEnd().getPiece();//////////////////////////////
        if (destPiece != null) {
            destPiece.setDead(true);
            move.setPieceDead(destPiece);
        }

        // castling?
//        if (sourcePiece != null && sourcePiece instanceof King && sourcePiece.isCastlingMove()) {
//            move.setCastlingMove(true);
//        }

        // store the move
        movesPlayed.add(move);
        System.out.println("faise 5");
        // move piece from the start box to end box
        move.getEnd().setPiece(move.getStart().getPiece());
        move.getStart().setPiece(null);
        System.out.println("faise 6");
        if (destPiece != null && destPiece instanceof King) {
            if (player.isWhiteSide()) {
                this.setStatus(GameStatus.WHITE_WIN);
            }
            else {
                this.setStatus(GameStatus.BLACK_WIN);
            }
        }
        System.out.println("faise 7");
        // set the current turn to the other player
        if (this.currentTurn == players[0]) {
            this.currentTurn = players[1];
        }
        else {
            this.currentTurn = players[0];
        }
        System.out.println("faise 8");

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
}
