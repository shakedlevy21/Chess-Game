package Game;
import java.util.Scanner;

import Game.Players.HumanPlayer;
import Game.Players.Player;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        Game game = new Game();
        Player p1 = new HumanPlayer(true);
        Player p2 = new HumanPlayer(false);
        game.initialize(p1, p2);

//        System.out.println("    A   B   C   D   E   F   G   H");
//        System.out.println("  ---------------------------------");
//        for (int i = 0; i < 8; i++) {
//            System.out.print((8 - i) + " "); // print rank
//            for (int j = 0; j < 8; j++) {
//                Piece p = game.getBoard().getBox(i, j).getPiece();
//                String symbol = (p == null) ? " " : p.print();
//                System.out.printf("| %-2s", symbol);
//            }
//            System.out.println("| " + (8 - i)); // close row
//            System.out.println("  ---------------------------------");
//        }
//        System.out.println("    A   B   C   D   E   F   G   H");

//        while (true) {
//            System.out.print("Player 1's turn: ");
//            System.out.print("Choose a piece: ");
//            int Xchoice = scanner.nextInt();
//            int Ychoice = scanner.nextInt();
//            game.
//
//            System.out.print("X Move: ");
//            int xmove = scanner.nextInt();
//            System.out.print("Y Move: ");
//            int ymove = scanner.nextInt();
//            game.playerMove(p1, xmove, ymove)
//        }


    }
}