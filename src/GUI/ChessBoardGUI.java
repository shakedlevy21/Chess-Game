package GUI;

import Game.*;
import Pieces.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ChessBoardGUI extends JPanel {
    private static final int TILE_SIZE = 80;
    private static final int BOARD_SIZE = 8;
    private static final int MARGIN = 40; // Space for letters/numbers

    private final Game game;
    private int selectedRow = -1;
    private int selectedCol = -1;

    public ChessBoardGUI(Game game) {
        this.game = game;

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int col = (e.getX() - MARGIN) / TILE_SIZE;
                int row = (e.getY() - MARGIN) / TILE_SIZE;

                if (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
                    if (selectedRow == row && selectedCol == col) {
                        selectedRow = -1;
                        selectedCol = -1;
                    } else {
                        selectedRow = row;
                        selectedCol = col;
                    }
                    repaint();
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Smooth text for letters/numbers
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Draw the board with margins for labels
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                boolean isWhite = (row + col) % 2 == 0;
                g2.setColor(isWhite ? new Color(240, 217, 181) : new Color(181, 136, 99));
                g2.fillRect(MARGIN + col * TILE_SIZE, MARGIN + row * TILE_SIZE, TILE_SIZE, TILE_SIZE);

                // Highlight selected square
                if (row == selectedRow && col == selectedCol) {
                    g2.setColor(new Color(255, 255, 0, 100));
                    g2.fillRect(MARGIN + col * TILE_SIZE, MARGIN + row * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }

                // Draw piece
                Piece p = null;
                try {
                    p = game.getBoard().getBox(row, col).getPiece();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (p != null) {
                    g2.setColor(Color.BLACK);
                    g2.setFont(new Font("SansSerif", Font.PLAIN, 40));
                    String symbol = p.print();
                    g2.drawString(symbol, MARGIN + col * TILE_SIZE + 20, MARGIN + row * TILE_SIZE + 55);
                }
            }
        }

        // Draw letters A-H
        g2.setFont(new Font("SansSerif", Font.BOLD, 20));
        for (int col = 0; col < BOARD_SIZE; col++) {
            char letter = (char) ('A' + col);
            int x = MARGIN + col * TILE_SIZE + TILE_SIZE / 2 - 5;

            // Top
            g2.drawString(String.valueOf(letter), x, MARGIN - 10);
            // Bottom
            g2.drawString(String.valueOf(letter), x, MARGIN + BOARD_SIZE * TILE_SIZE + 25);
        }

        // Draw numbers 8-1
        for (int row = 0; row < BOARD_SIZE; row++) {
            int number = BOARD_SIZE - row;
            int y = MARGIN + row * TILE_SIZE + TILE_SIZE / 2 + 5;

            // Left
            g2.drawString(String.valueOf(number), MARGIN - 20, y);
            // Right
            g2.drawString(String.valueOf(number), MARGIN + BOARD_SIZE * TILE_SIZE + 10, y);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        int size = BOARD_SIZE * TILE_SIZE + MARGIN * 2;
        return new Dimension(size, size);
    }

    public static void main(String[] args) {
        Game game = new Game(); // Make sure this initializes the board
        JFrame frame = new JFrame("Chess Board");
        ChessBoardGUI board = new ChessBoardGUI(game);
        frame.add(board);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}