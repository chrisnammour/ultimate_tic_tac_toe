package game;

import java.awt.*;
import java.util.ArrayList;
import java.util.Stack;

import static game.Main.*;

/** Represents the current state of the board, with 3x3 * 9 = 81 squares.
 * Each square can be empty, X, or O. Each subBoard is assigned a winner.
 * Handles making moves, undoing them, and checking for a winning position.
 * Also draws squares. Can be copied to simulate moves. */
public class Board {
    /** All squares in this Board, saved as a 4d array.
     * The Board is divided into 3x3 sub-boards, each being a 3x3 array. */
    private final SquareFill[][][][] squares = new SquareFill[3][3][3][3];
    /** The status of each sub-board; EMPTY means nobody has claimed it yet. */
    private final SquareFill[][] subBoards = new SquareFill[3][3];
    /** A list of square coordinates, in order of the moves made on them. */
    private final Stack<int[]> moves = new Stack<>();
    /** The winner player's ID. Negative if neither player has won. */
    private SquareFill winner = SquareFill.EMPTY;

    /** Initializes a game Board by making all squares empty. */
    public Board() {
        for (int boardX = 0; boardX < 3; boardX += 1) {
            for (int boardY = 0; boardY < 3; boardY += 1) {
                for (int x = 0; x < 3; x += 1) {
                    for (int y = 0; y < 3; y += 1) {
                        squares[boardX][boardY][x][y] = SquareFill.EMPTY;
                    }
                }
                subBoards[boardX][boardY] = SquareFill.EMPTY;
            }
        }
    }

    /** Initializes a new board by deep-copying all attributes of an existing Board. */
    public Board(Board b) {
        for (int boardX = 0; boardX < 3; boardX += 1) {
            for (int boardY = 0; boardY < 3; boardY += 1) {
                for (int x = 0; x < 3; x += 1) {
                    for (int y = 0; y < 3; y += 1) {
                        squares[boardX][boardY][x][y] = b.squares[boardX][boardY][x][y];
                    }
                }
                subBoards[boardX][boardY] = b.subBoards[boardX][boardY];
            }
        }
        moves.addAll(b.moves);
        winner = b.getWinner();
    }

    /** Sets the current fill to X or O, depending on player ID, assumed 0 or 1.
     * Only changes if possible; returns whether it was changed. */
    public boolean makeMove(int[] coords, int pid) {
        if (isLegal(coords)) {
            if (pid == 0) {
                squares[coords[0]][coords[1]][coords[2]][coords[3]] = SquareFill.X;
            } else {
                squares[coords[0]][coords[1]][coords[2]][coords[3]] = SquareFill.O;
            }
            moves.add(coords);
            updateWinner(coords);
            return true;
        }
        return false;
    }

    /** For the given move coordinates, checks if the subBoard has been won, and
     * updates its contents accordingly. Also checks and updates the overall board. */
    private void updateWinner(int[] moveCoords) {
        int boardX = moveCoords[0], boardY = moveCoords[1];
        subBoards[boardX][boardY] = checkThreeByThree(squares[boardX][boardY]);
        winner = checkThreeByThree(subBoards);
    }

    /** Undoes the last N moves made, returns whether the operation was successful. */
    public boolean undo(int n) {
        if (moves.size() >= n) {
            for (int i = 0; i < n; i += 1) {
                int[] last = moves.pop();
                squares[last[0]][last[1]][last[2]][last[3]] = SquareFill.EMPTY;
                subBoards[last[0]][last[1]] = SquareFill.EMPTY;
                updateWinner(last);
            }
            return true;
        }
        return false;
    }

    /** Checks if a 3x3 board has a winner, and returns it.
     * If none, returns EMPTY, and if the board is full, returns DRAW. */
    private static SquareFill checkThreeByThree(SquareFill[][] subBoard) {
        for (int i = 0; i < 3; i += 1) {
            if ((subBoard[i][0] == SquareFill.X || subBoard[i][0] == SquareFill.O)
                    && subBoard[i][0] == subBoard[i][1]
                    && subBoard[i][1] == subBoard[i][2]) {
                return subBoard[i][0];
            }
        }
        for (int j = 0; j < 3; j += 1) {
            if ((subBoard[0][j] == SquareFill.X || subBoard[0][j] == SquareFill.O)
                    && subBoard[0][j] == subBoard[1][j]
                    && subBoard[1][j] == subBoard[2][j]) {
                return subBoard[0][j];
            }
        }
        if ((subBoard[0][0] == SquareFill.X || subBoard[0][0] == SquareFill.O)
                && subBoard[0][0] == subBoard[1][1]
                && subBoard[1][1] == subBoard[2][2]) {
            return subBoard[0][0];
        }
        if ((subBoard[0][2] == SquareFill.X || subBoard[0][2] == SquareFill.O)
                && subBoard[0][2] == subBoard[1][1]
                && subBoard[1][1] == subBoard[2][0]) {
            return subBoard[0][2];
        }
        for (int i = 0; i < 3; i += 1) {
            for (int j = 0; j < 3; j += 1) {
                if (subBoard[i][j] == SquareFill.EMPTY) {
                    return SquareFill.EMPTY;
                }
            }
        }
        return SquareFill.DRAW;
    }

    /** Returns whether a legal move is possible at [boardX, boardY, x, y].
     * Returns false otherwise, or if the coordinates are invalid. */
    private boolean isLegal(int[] coords) {
        if (coords == null || coords.length != 4) {
            return false;
        }
        int nextBoardX = coords[0], nextBoardY = coords[1],
            nextX = coords[2], nextY = coords[3];
        if (!validSquare(nextBoardX, nextBoardY, nextX, nextY)
                || subBoards[nextBoardX][nextBoardY] != SquareFill.EMPTY
                || squares[nextBoardX][nextBoardY][nextX][nextY] != SquareFill.EMPTY) {
            return false;
        }
        if (moves.size() > 0) {
            int[] lastCoords = moves.peek();
            int lastBoardX = lastCoords[0],
                lastBoardY = lastCoords[1],
                lastX = lastCoords[2],
                lastY = lastCoords[3];
            // If both the previous board and the new board are not filled, then
            // the next move must be in the board specified by lastX and lastY.
            // Else, can be anywhere.
            if (subBoards[lastBoardX][lastBoardY] == SquareFill.EMPTY
                    && subBoards[lastX][lastY] == SquareFill.EMPTY) {
                return nextBoardX == lastX && nextBoardY == lastY;
            }
        }
        return true;
    }

    /** Returns a list of all legal moves in the board. If both the previous
     *  board and the new board are not filled, then the next move must be in
     *  the board specified by lastX and lastY. Else, can be anywhere. */
    public ArrayList<int[]> legalMoves() {
        if (winner != SquareFill.EMPTY) {
            return new ArrayList<>();
        }
        if (moves.size() == 0) {
            return emptySquares();
        }
        int[] lastCoords = moves.peek();
        int lastBoardX = lastCoords[0],
                lastBoardY = lastCoords[1],
                lastX = lastCoords[2],
                lastY = lastCoords[3];
        if (subBoards[lastBoardX][lastBoardY] == SquareFill.EMPTY
                && subBoards[lastX][lastY] == SquareFill.EMPTY) {
            ArrayList<int[]> legal = new ArrayList<>();
            for (int x = 0; x < 3; x += 1) {
                for (int y = 0; y < 3; y += 1) {
                    if (squares[lastX][lastY][x][y] == SquareFill.EMPTY) {
                        legal.add(new int[]{lastX, lastY, x, y});
                    }
                }
            }
            return legal;
        } else {
            return emptySquares();
        }
    }

    /** Returns a list of all empty squares in empty subBoards. */
    private ArrayList<int[]> emptySquares() {
        ArrayList<int[]> empty = new ArrayList<>();
        for (int boardX = 0; boardX < 3; boardX += 1) {
            for (int boardY = 0; boardY < 3; boardY += 1) {
                if (subBoards[boardX][boardY] == SquareFill.EMPTY) {
                    for (int x = 0; x < 3; x += 1) {
                        for (int y = 0; y < 3; y += 1) {
                            if (squares[boardX][boardY][x][y] == SquareFill.EMPTY) {
                                empty.add(new int[]{boardX, boardY, x, y});
                            }
                        }
                    }
                }
            }
        }
        return empty;
    }

    /** Draws all squares at their locations. */
    public void drawAll(Graphics g) {
        for (int boardX = 0; boardX < 3; boardX += 1) {
            for (int boardY = 0; boardY < 3; boardY += 1) {
                for (int x = 0; x < 3; x += 1) {
                    for (int y = 0; y < 3; y += 1) {
                        drawSquare(new int[]{boardX, boardY, x, y}, false, g);
                    }
                }
                drawSubBoard(boardX, boardY, g);
            }
        }
    }

    /** Draws the square at [boardX, boardY, x, y] on G, as X, O or EMPTY.
     * If HIGHLIGHT is true, sets the background to pink. */
    public void drawSquare(int[] coords, boolean highlight, Graphics g) {
        int[] corner = squarePixels(coords);
        int px = corner[0], py = corner[1];

        if (highlight) {
            g.setColor(new Color(1, 0, 0, 0.1f));
        } else {
            g.setColor(bgColor);
        }
        g.fillRect(px, py, squareWidth, squareWidth);
        SquareFill s = getSquare(coords);
        if (s == SquareFill.X) {
            drawX(px, py, squareWidth, g);
        } else if (s == SquareFill.O) {
            drawO(px, py, squareWidth, g);
        }

        int x = coords[2], y = coords[3];
        g.setColor(new Color(0, 0, 0));
        if (x > 0) {
            g.drawLine(px, py, px, py + squareWidth);
        }
        if (y > 0) {
            g.drawLine(px, py, px + squareWidth, py);
        }
        if (x < 2) {
            g.drawLine(px + squareWidth, py, px + squareWidth, py + squareWidth);
        }
        if (y < 2) {
            g.drawLine(px, py + squareWidth, px + squareWidth, py + squareWidth);
        }
    }

    /** Draws the subBoard which contains the given square [boardX, boardY, x, y]. */
    public void drawSubBoard(int[] coords, Graphics g) {
        drawSubBoard(coords[0], coords[1], g);
    }

    /** Draws the subBoard at [boardX, boardY] on G, as X, O, DRAW, or EMPTY. */
    private void drawSubBoard(int boardX, int boardY, Graphics g) {
        int[] corner = squarePixels(new int[]{boardX, boardY, 0, 0});
        int px = corner[0], py = corner[1];

        SquareFill s = subBoards[boardX][boardY];
        if (s != SquareFill.EMPTY) {
            g.setColor(new Color(0f, 0f, 0f, 0.1f));
            g.fillRect(px, py, squareWidth * 3, squareWidth * 3);
            if (s == SquareFill.X) {
                drawX(px, py, squareWidth * 3, g);
            } else if (s == SquareFill.O) {
                drawO(px, py, squareWidth * 3, g);
            }
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(4));
        g2d.setColor(new Color(0, 0, 0));
        if (boardX > 0) {
            g.drawLine(px, py, px, py + squareWidth * 3);
        }
        if (boardY > 0) {
            g.drawLine(px, py, px + squareWidth * 3, py);
        }
        if (boardX < 2) {
            g.drawLine(px + squareWidth * 3, py, px + squareWidth * 3, py + squareWidth * 3);
        }
        if (boardY < 2) {
            g.drawLine(px, py + squareWidth * 3, px + squareWidth * 3, py + squareWidth * 3);
        }
        g2d.setStroke(new BasicStroke());
    }

    /** Draws an O at pixels PX and PY, on G. Nested in a square of given WIDTH. */
    private void drawO(int px, int py, int width, Graphics g) {
        int outerDelta = width / 5,
            outerDiameter = outerDelta * 3,
            innerDelta = width / 4,
            innerDiameter = width / 2,
            midDiameter = (innerDiameter + outerDiameter) / 2,
            midDelta = (innerDelta + outerDelta) / 2;
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke((float) (outerDiameter - innerDiameter) / 2));
        g2d.setColor(new Color(0, 0, 150));
        g2d.drawOval(px + midDelta, py + midDelta, midDiameter, midDiameter);
        g2d.setStroke(new BasicStroke());
        g2d.setColor(new Color(0, 0, 0));
        g2d.drawOval(px + outerDelta, py + outerDelta, outerDiameter, outerDiameter);
        g2d.drawOval(px + innerDelta, py + innerDelta, innerDiameter, innerDiameter);
    }

    /** Draws an X at pixels PX and PY, on G. */
    private void drawX(int px, int py, int width, Graphics g) {
        int bigDelta = width / 4,
            smallDelta = width / 5,
            diff = bigDelta - smallDelta;
        int x1 = px + bigDelta,
            x2 = px + (width/2),
            x3 = px + width - bigDelta,
            x4 = px + width - smallDelta,
            x5 = x2 + diff,
            x6 = x4,
            x7 = x3,
            x8 = x2,
            x9 = x1,
            x10 = px + smallDelta,
            x11 = x2 - diff,
            x12 = x10;
        int y1 = py + smallDelta,
                y2 = py + (width/2) - diff,
                y3 = y1,
                y4 = py + bigDelta,
                y5 = py + (width/2),
                y6 = py + width - bigDelta,
                y7 = py + width - smallDelta,
                y8 = y5 + diff,
                y9 = y7,
                y10 = y6,
                y11 = y5,
                y12 = y4;
        g.setColor(new Color(150, 0, 0));
        g.fillPolygon(new int[]{x1, x6, x7, x12},
                        new int[]{y1, y6, y7, y12}, 4);
        g.fillPolygon(new int[]{x3, x4, x9, x10},
                        new int[]{y3, y4, y9, y10}, 4);

        int[] xs = new int[]{x1, x2, x3, x4, x5, x6, x7, x8, x9, x10, x11, x12, x1},
            ys = new int[]{y1, y2, y3, y4, y5, y6, y7, y8, y9, y10, y11, y12, y1};
        g.setColor(new Color(0, 0, 0));
        for (int i = 0; i < 12; i += 1) {
            g.drawLine(xs[i], ys[i], xs[i+1], ys[i+1]);
        }
    }

    /** Returns the top-left pixel for the square at [boardX, boardY, x, y]. */
    private static int[] squarePixels(int[] coords) {
        int boardX = coords[0], boardY = coords[1], x = coords[2], y = coords[3];
        int boardPX = squareWidth + squareWidth * 3 * boardX,
            boardPY = squareWidth + squareWidth * 3 * boardY;
        int px = boardPX + squareWidth * x,
            py = boardPY + squareWidth * y;

        return new int[]{px, py};
    }

    /** Returns the 3x3 array of subboards. */
    public SquareFill[][] getSubBoards() {
        return subBoards;
    }

    /** Returns the 3x3 sub board array at (boardX, boardY). */
    public SquareFill[][] getSubBoard(int boardX, int boardY) {
        return squares[boardX][boardY];
    }

    /** Returns the square type at (boardX, boardY, x, y). Null if invalid. */
    public SquareFill getSquare(int boardX, int boardY, int x, int y) {
        if (validSquare(boardX, boardY, x, y)) {
            return squares[boardX][boardY][x][y];
        }
        return null;
    }

    /** Returns the square type at [boardX, boardY, x, y]. Null if invalid. */
    public SquareFill getSquare(int[] coords) {
        if (coords == null || coords.length != 4) {
            return null;
        }
        return getSquare(coords[0], coords[1], coords[2], coords[3]);
    }

    /** Returns whether the coordinates (boardX, boardY, x, y) are valid. */
    private boolean validSquare(int boardX, int boardY, int x, int y) {
        return x < 3 && y < 3 && boardX < 3 && boardY < 3
                && x >= 0 && y >= 0 && boardX >= 0 && boardY >= 0;
    }

    /** Returns the current winner; negative if no one has won this board. */
    public SquareFill getWinner() {
        return winner;
    }

    @Override
    public String toString() {
        String str = "";
        for (int boardY = 0; boardY < 3; boardY += 1) {
            for (int y = 0; y < 3; y += 1) {
                for (int boardX = 0; boardX < 3; boardX += 1) {
                    for (int x = 0; x < 3; x += 1) {
                        str += squares[boardX][boardY][x][y].toString() + " ";
                    }
                    str += " ";
                }
                str += "\n";
            }
            str += "\n";
        }
        return str;
    }

    public SquareFill[][][][] getSquares() {
        return squares;
    }

    /** All possible states for a square to be in. */
    public enum SquareFill {
        EMPTY {
            public String toString() {
                return "_";
            }
        },
        O {
            public String toString() {
                return "o";
            }
            public int countO() {
                return 1;
            }
        },
        X {
            public String toString() {
                return "x";
            }
            public int countX() {
                return 1;
            }
        },
        DRAW {
            public int countDraw() {
                return 1;
            }
        };

        public int countX() {
            return 0;
        }

        public int countO() {
            return 0;
        }

        public int countDraw() {
            return 0;
        }
    }
}
