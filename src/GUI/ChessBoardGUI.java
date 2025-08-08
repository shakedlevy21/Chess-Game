
package GUI;

import Game.*;
import Game.Players.Player;
import Pieces.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ChessBoardGUI extends JPanel {
    private static final int TILE_SIZE = 80;
    private static final int BOARD_SIZE = 8;
    private static final int MARGIN = 30;

    private final Game game;
    private int selectedRow = -1;
    private int selectedCol = -1;

    // Store available spots for highlighting
    private List<Spot> availableSpots = null;

    public ChessBoardGUI(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(BOARD_SIZE * TILE_SIZE + MARGIN * 2
                ,BOARD_SIZE * TILE_SIZE + MARGIN * 2));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int col = (e.getX() - MARGIN) / TILE_SIZE;
                int row = (e.getY() - MARGIN) / TILE_SIZE;

                if (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
                    if (selectedRow == row && selectedCol == col) {
                        // Clicked the same piece again → deselect it
                        selectedRow = -1;
                        selectedCol = -1;
                        availableSpots = null;
                        repaint();
                        return;
                    }

                    Piece piece = null;
                    try {
                        piece = game.getBoard().getBox(row, col).getPiece();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }

                    if (selectedRow == -1 && selectedCol == -1) {
                        // No piece selected → try to select one
                        if (piece != null && piece.isWhite() == game.getCurrentTurn().isWhiteSide()) {
                            selectedRow = row;
                            selectedCol = col;
                            try {
                                availableSpots = game.getMovesAvaliable(game.getBoard().getBox(row, col));
                            } catch (Exception ex) {
                                availableSpots = null;
                            }
                            repaint();
                        }
                    } else {
                        // Store current player and opponent before move
                        Player currentPlayer = game.getCurrentTurn();
                        Player opponent = currentPlayer == game.getPlayers()[0] ? game.getPlayers()[1] : game.getPlayers()[0];

                        try {
                            boolean moved = game.playerMove(game.getCurrentTurn(), selectedRow, selectedCol, row, col);
                            if (moved) {
                                boolean isCheckmate = game.isCheckmate(game.getOpponent(game.getCurrentTurn()));
                                boolean isCheck = game.isCheck(game.getOpponent(game.getCurrentTurn()));

                                if (isCheckmate) {
                                    showPopup("Checkmate! " + (game.getCurrentTurn().isWhiteSide() ? "White" : "Black") + " wins!");
                                } else if (isCheck) {
                                    showPopup("Check!");
                                }

                                selectedRow = -1;
                                selectedCol = -1;
                                availableSpots = null;
                                repaint();
                            }
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            selectedRow = -1;
                            selectedCol = -1;
                            availableSpots = null;
                            repaint();
                        }
                    }
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(new Font("Arial", Font.BOLD, 14));
        for (int i = 0; i < BOARD_SIZE; i++) {
            String colLabel = String.valueOf((char) ('a' + i));
            g.drawString(colLabel, MARGIN + i * TILE_SIZE + TILE_SIZE / 2 - 5, MARGIN - 10);
            g.drawString(colLabel, MARGIN + i * TILE_SIZE + TILE_SIZE / 2 - 5, MARGIN + BOARD_SIZE * TILE_SIZE + 20);

            String rowLabel = String.valueOf(8 - i);
            g.drawString(rowLabel, MARGIN - 20, MARGIN + i * TILE_SIZE + TILE_SIZE / 2 + 5);
            g.drawString(rowLabel, MARGIN + BOARD_SIZE * TILE_SIZE + 10, MARGIN + i * TILE_SIZE + TILE_SIZE / 2 + 5);
        }

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                boolean isWhiteTile = (row + col) % 2 == 0;
                Color lightTile = new Color(200, 220, 255);
                Color darkTile  = new Color(70, 120, 180);

                g.setColor(isWhiteTile ? lightTile : darkTile);
                g.fillRect(MARGIN + col * TILE_SIZE, MARGIN + row * TILE_SIZE, TILE_SIZE, TILE_SIZE);

                if (row == selectedRow && col == selectedCol) {
                    Color selectionHighlight = new Color(255, 215, 0, 128);
                    g.setColor(selectionHighlight);
                    g.fillRect(MARGIN + col * TILE_SIZE, MARGIN + row * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }

                if (availableSpots != null) {
                    for (Spot spot : availableSpots) {
                        if (spot.getX() == row && spot.getY() == col) {
                            Color moveHighlight = new Color(144, 238, 144, 180);
                            g.setColor(moveHighlight);
                            g.fillRect(MARGIN + col * TILE_SIZE, MARGIN + row * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                        }
                    }
                }

                Piece piece = null;
                try {
                    piece = game.getBoard().getBox(row, col).getPiece();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (piece != null) {
                    String symbol = piece.print();
                    g.setColor(Color.BLACK);
                    g.setFont(new Font("SansSerif", Font.PLAIN, 36));
                    g.drawString(symbol, MARGIN + col * TILE_SIZE + TILE_SIZE / 4,
                            MARGIN + row * TILE_SIZE + 3 * TILE_SIZE / 4);
                }
            }
        }
    }

    private void showPopup(String message) {
        JOptionPane.showMessageDialog(this, message, "Game Status", JOptionPane.INFORMATION_MESSAGE);
    }
}
