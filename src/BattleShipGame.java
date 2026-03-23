/**
 * Main game controller for Battleship.
 * Manages game state, counters, and win/loss logic.
 */
public class BattleShipGame {
    private Board board;
    private int missCounter;      // consecutive misses [0-5]
    private int strikeCounter;    // strikes [0-3]
    private int totalMissCounter; // total misses [0-83]
    private int totalHitCounter;  // total hits [0-17]
    private boolean gameOver;

    // Total ship cells: 5+4+3+3+2 = 17
    public static final int TOTAL_SHIP_CELLS = 17;
    // Max possible misses: 100 - 17 = 83
    public static final int MAX_MISSES = 83;
    // Consecutive misses before a strike
    public static final int MISSES_PER_STRIKE = 5;
    // Strikes before game over
    public static final int MAX_STRIKES = 3;

    /**
     * Constructs a new BattleShipGame and starts the game.
     */
    public BattleShipGame() {
        newGame();
    }

    /**
     * Starts a new game: resets counters, creates board, places ships.
     */
    public void newGame() {
        board = new Board();
        board.placeShipsRandomly();
        missCounter = 0;
        strikeCounter = 0;
        totalMissCounter = 0;
        totalHitCounter = 0;
        gameOver = false;
    }

    /**
     * Fires at the cell at (row, col).
     * Updates all counters and checks for win/loss.
     *
     * @param row row to fire at (0-9)
     * @param col column to fire at (0-9)
     * @return result string: "HIT", "MISS", "SUNK", "WIN", or "LOSS"
     */
    public String fireAt(int row, int col) {
        if (gameOver) {
            return "GAME_OVER";
        }

        Cell cell = board.getCell(row, col);

        if (cell.isFiredUpon()) {
            return "ALREADY_FIRED";
        }

        String result = cell.fire();

        if (result.equals("HIT")) {
            totalHitCounter++;
            missCounter = 0; // reset consecutive miss counter on hit

            Ship ship = cell.getShip();
            if (ship.isSunk()) {
                if (board.allShipsSunk()) {
                    gameOver = true;
                    return "WIN";
                }
                return "SUNK";
            }
            return "HIT";
        } else {
            // MISS
            totalMissCounter++;
            missCounter++;

            if (missCounter >= MISSES_PER_STRIKE) {
                strikeCounter++;
                missCounter = 0;

                if (strikeCounter >= MAX_STRIKES) {
                    gameOver = true;
                    return "LOSS";
                }
            }
            return "MISS";
        }
    }

    /**
     * @return true if the player has sunk all ships
     */
    public boolean isGameWon() {
        return gameOver && board.allShipsSunk();
    }

    /**
     * @return true if the player has 3 strikes
     */
    public boolean isGameLost() {
        return gameOver && strikeCounter >= MAX_STRIKES;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getMissCounter() {
        return missCounter;
    }

    public int getStrikeCounter() {
        return strikeCounter;
    }

    public int getTotalMissCounter() {
        return totalMissCounter;
    }

    public int getTotalHitCounter() {
        return totalHitCounter;
    }

    public Board getBoard() {
        return board;
    }
}