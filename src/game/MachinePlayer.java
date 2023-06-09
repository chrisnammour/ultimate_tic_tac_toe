package game;

import java.util.ArrayList;
import static game.Main.randomizer;
import static game.Board.SquareFill;

/** Generates moves intelligently based on the state of the board.
 * Always assumes it is playing O's. */
public class MachinePlayer extends Player {
    /** A magnitude greater than a normal value. */
    private static final int INFTY = Integer.MAX_VALUE;
    /** Whether this player should stop searching for a move. */
    private boolean terminate = false;
    /** The ID of this player; 0 for X (goes first), 1 for O's (goes second). */
    private final int pid;
    /** Saves moves discovered by findMove. */
    private int[] foundMove;

    public MachinePlayer(int pid) {
        this.pid = pid;
    }

    @Override
    public int[] getMove(Board b) {
        if (foundMove != null) {
            return foundMove;
        }
        Board newBoard = new Board(b);
        if (pid == 0) {
            findMinMove(newBoard, getDepth(b), true, -INFTY, INFTY);
        } else {
            findMaxMove(newBoard, getDepth(b), true, -INFTY, INFTY);
        }

        if (terminate) {
            return null;
        }

        int[] decision = foundMove;
        foundMove = null;
        if (decision == null) {
            ArrayList<int[]> legalMoves = b.legalMoves();
            int i = randomizer.nextInt(legalMoves.size());
            decision = legalMoves.get(i);
        }
        terminate = false;
        return decision;
    }

    /** Find a move from position BOARD and return its value, assuming
     *  the player is O. The function records the move found in foundMove
     *  iff SAVEMOVE. The move should have maximal value and have value < BETA.
     *  Subsequent moves test for ALPHA as they call findMaxMove on Black.
     *  Searches up to DEPTH levels. Searching at level 0 simply returns
     *  a static estimate of the board value and does not set foundMove.
     *  To terminate the search, returns the worst possible max. */
    private int findMaxMove(Board board, int depth, boolean saveMove,
                              int alpha, int beta) {
        if (terminate) {
            return -INFTY;
        }
        switch (board.getWinner()) {
            case X:
                return -INFTY;
            case O:
                return INFTY;
        }
        if (depth == 0) {
            return evaluateBoard(board);
        }
        ArrayList<int[]> moves = board.legalMoves();
        for (int[] move : moves) {
            board.makeMove(move, 1);
            SquareFill winner = board.getWinner();
            board.undo(1);
            if (winner == SquareFill.O) {
                if (saveMove) {
                    foundMove = move;
                }
                return INFTY;
            }
        }
        int score;
        int maxMove = -INFTY;
        for (int[] move : moves) {
            board.makeMove(move, 1);
            score = findMinMove(board, depth - 1, false, alpha, beta);
            board.undo(1);
            if (score > maxMove) {
                alpha = maxMove = score;
                if (saveMove) {
                    foundMove = move;
                }
            }
            if (alpha >= beta) {
                return score;
            }
        }
        return maxMove;
    }

    /** Find a move from position BOARD and return its value, assuming
     *  the player is X. The function records the move found in foundMove
     *  iff SAVEMOVE. The move should have minimal value and have value > ALPHA.
     *  Subsequent moves test for BETA as they call findMaxMove on White.
     *  Searches up to DEPTH levels. Searching at level 0 simply returns
     *  a static estimate of the board value and does not set foundMove.
     *  To terminate the search, returns the worst possible min. */
    private int findMinMove(Board board, int depth, boolean saveMove,
                              int alpha, int beta) {
        if (terminate) {
            return INFTY;
        }
        switch (board.getWinner()) {
            case X:
                return -INFTY;
            case O:
                return INFTY;
        }
        if (depth == 0) {
            return evaluateBoard(board);
        }
        ArrayList<int[]> moves = board.legalMoves();
        for (int[] move : moves) {
            board.makeMove(move, 0);
            SquareFill winner = board.getWinner();
            board.undo(1);
            if (winner == SquareFill.X) {
                if (saveMove) {
                    foundMove = move;
                }
                return -INFTY;
            }
        }
        int score;
        int minMove = INFTY;
        for (int[] move : moves) {
            board.makeMove(move, 0);
            score = findMaxMove(board, depth - 1, false, alpha, beta);
            board.undo(1);
            if (score < minMove) {
                beta = minMove = score;
                if (saveMove) {
                    foundMove = move;
                }
            }
            if (alpha >= beta) {
                return score;
            }
        }
        return minMove;
    }

    /** Assigns a score to the board, more positive if in O's favor. */
    private static int evaluateBoard(Board b) {
        int score = evaluateThreeByThree(b.getSubBoards(), true);
        if (score == Integer.MAX_VALUE || score == Integer.MIN_VALUE) {
            return score;
        }
        for (int boardX = 0; boardX < 3; boardX += 1) {
            for (int boardY = 0; boardY < 3; boardY += 1) {
                score += evaluateThreeByThree(b.getSubBoard(boardX, boardY), false);
            }
        }
        return score;
    }

    /** Assigns a score to a 3x3 board, depending on whether it's the full board.
     * Checks all lines and gives each one a score according to win potential. */
    private static int evaluateThreeByThree(SquareFill[][] board, boolean fullBoard) {
        int score = 0;
        for (int[] lineCount : lineCounts(board)) {
            int countO = lineCount[0], countX = lineCount[1], countDraw = lineCount[2];
            if (countDraw > 0) {
                continue;
            }
            if (countO == 3) {
                return fullBoard ? Integer.MAX_VALUE : 50;
            } else if (countO == 2 && countX == 0) {
                score += fullBoard ? 100 : 10;
            } else if (countO == 1 && countX == 0) {
                score += fullBoard ? 50 : 2;
            } else if (countO == 0 && countX == 1) {
                score += fullBoard ? -50 : -2;
            } else if (countO == 0 && countX == 2) {
                score += fullBoard ? -100 : -10;
            } else if (countX == 3) {
                return fullBoard ? Integer.MIN_VALUE : -50;
            }
        }
        return score;
    }

    /** Returns the number of X's and O's on each of the 8 lines of the board. */
    private static int[][] lineCounts(SquareFill[][] board) {
        int[][] counts = new int[8][3];
        int i = 0, countO, countX, countD;
        for (; i < 3; i += 1) {
            countO = board[i][0].countO() + board[i][1].countO() + board[i][2].countO();
            countX = board[i][0].countX() + board[i][1].countX() + board[i][2].countX();
            countD = board[i][0].countDraw() + board[i][1].countDraw() + board[i][2].countDraw();
            counts[i] = new int[]{countO, countX, countD};
        }
        for (int j = 0; j < 3; i += 1, j += 1) {
            countO = board[0][j].countO() + board[1][j].countO() + board[2][j].countO();
            countX = board[0][j].countX() + board[1][j].countX() + board[2][j].countX();
            countD = board[0][j].countDraw() + board[1][j].countDraw() + board[2][j].countDraw();
            counts[i] = new int[]{countO, countX, countD};
        }
        countO = board[0][0].countO() + board[1][1].countO() + board[2][2].countO();
        countX = board[0][0].countX() + board[1][1].countX() + board[2][2].countX();
        countD = board[0][0].countDraw() + board[1][1].countDraw() + board[2][2].countDraw();
        counts[6] = new int[]{countO, countX, countD};

        countO = board[0][2].countO() + board[1][1].countO() + board[2][0].countO();
        countX = board[0][2].countX() + board[1][1].countX() + board[2][0].countX();
        countD = board[0][2].countDraw() + board[1][1].countDraw() + board[2][0].countDraw();
        counts[7] = new int[]{countO, countX, countD};
        return counts;
    }

    /** Returns the max search depth, calculated from the number of empty
     * squares still remaining in B. */
    private static int getDepth(Board b) {
        int numPossibilities = b.legalMoves().size();
        if (numPossibilities > 9) {
            return 5;
        }
        return 7;
    }

    @Override
    public void giveUp() {
        terminate = true;
    }
}
