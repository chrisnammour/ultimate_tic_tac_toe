package game;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Arrays;

import static game.Main.squareWidth;

/** Monitors the screen for any clicks, and converts them into squares and moves
 * to be sent to the gameFrame for processing. */
public class InputMouse implements MouseListener {

    /** Tracks the last square clicked, to be compared to release.
     * Stores null if not clicked on a valid square. */
    private static int[] clickCoords = null;

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    /** Saves the square which was clicked on, awaiting release. */
    @Override
    public void mousePressed(MouseEvent e) {
        Point p = e.getPoint();
        clickCoords = squareCoords(p.x, p.y);
    }

    /** If the mouse was released on the same square as it was clicked,
     * sends a move to the gameframe for eventual processing as a human's move,
     * regardless of whether the move is legal. Resets the cached square. */
    @Override
    public void mouseReleased(MouseEvent e) {
        Point p = e.getPoint();
        int[] releaseCoords = squareCoords(p.x, p.y);
        if (Arrays.equals(releaseCoords, clickCoords)) {
            Main.getGUI().getGameFrame().sendMove(clickCoords);
        }
        clickCoords = null;
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    /** Returns the integer coordinates [board, x, y] corresponding to the given
     * pixel coordinates (px, py). Null if not on a square. */
    private static int[] squareCoords(int px, int py) {
        int squareX = px / squareWidth - 1;
        int squareY = py / squareWidth - 1;
        if (squareX < 0 || squareX >= 9 || squareY < 0 || squareY >= 9) {
            return null;
        }
        int x = squareX % 3,
            y = squareY % 3,
            boardX = squareX / 3,
            boardY = squareY / 3,
            numBoard = 3 * boardY + boardX;
        return new int[]{numBoard, x, y};
    }
}
