package Game;
import java.util.List;
import java.util.Scanner;

import GUI.ChessBoardGUI;
import Game.Players.HumanPlayer;
import Game.Players.Player;

import javax.swing.*;

public class Main {



    public static void main(String[] args) throws Exception {
        // Create players
        Player p1 = new HumanPlayer(true);   // White
        Player p2 = new HumanPlayer(false);  // Black

        // Initialize game
        Game game = new Game();
        game.initialize(p1, p2);

        // Create GUI
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Chess");
            ChessBoardGUI gui = new ChessBoardGUI(game);

            frame.add(gui);
            frame.pack();
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
        });

        // Optional: Keep console output for debugging
        // printBoardToConsole(game);
    }

    /**
     * Optional: Console printing for debugging
     */
    private static void printBoardToConsole(Game game) {
        System.out.println("Starting Chess Board:");
        game.print();
    }
}