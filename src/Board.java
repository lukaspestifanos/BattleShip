import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents the 10x10 Battleship game board.
 * Manages a grid of Cell objects and handles ship placement.
 */
public class Board {
    public static final int ROWS = 10;
    public static final int COLS = 10;

    private Cell[][] grid;
    private List<Ship> ships;
    private Random random;

    /**
     * Constructs a new Board with a 10x10 grid of blank cells.
     */
    public Board() {
        grid = new Cell[ROWS][COLS];
        ships = new ArrayList<>();
        random = new Random();

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                grid[r][c] = new Cell(r, c);
            }
        }
    }

    /**
     * Places all 5 ships {5, 4, 3, 3, 2} randomly on the board.
     * Ships are placed in descending order of size for efficiency.
     * Ships cannot overlap but can be adjacent.
     */
    public void placeShipsRandomly() {
        int[] sizes = {5, 4, 3, 3, 2};

        for (int size : sizes) {
            Ship ship = new Ship(size);
            boolean placed = false;

            while (!placed) {
                boolean horizontal = random.nextBoolean();
                List<int[]> validPositions = findValidPositions(size, horizontal);

                if (!validPositions.isEmpty()) {
                    int[] pos = validPositions.get(random.nextInt(validPositions.size()));
                    placeShip(ship, pos[0], pos[1], horizontal);
                    placed = true;
                }
                // If no valid positions found for this orientation, loop will try again
                // with a new random orientation
            }
            ships.add(ship);
        }
    }

    /**
     * Finds all valid starting positions for a ship of the given size and orientation.
     * @param size ship size
     * @param horizontal true for horizontal placement
     * @return list of [row, col] starting positions
     */
    private List<int[]> findValidPositions(int size, boolean horizontal) {
        List<int[]> positions = new ArrayList<>();

        if (horizontal) {
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c <= COLS - size; c++) {
                    if (canPlace(r, c, size, true)) {
                        positions.add(new int[]{r, c});
                    }
                }
            }
        } else {
            for (int r = 0; r <= ROWS - size; r++) {
                for (int c = 0; c < COLS; c++) {
                    if (canPlace(r, c, size, false)) {
                        positions.add(new int[]{r, c});
                    }
                }
            }
        }
        return positions;
    }

    /**
     * Checks whether a ship can be placed starting at (row, col).
     * @param row starting row
     * @param col starting column
     * @param size ship size
     * @param horizontal true for horizontal
     * @return true if all required cells are blank (no overlap)
     */
    private boolean canPlace(int row, int col, int size, boolean horizontal) {
        for (int i = 0; i < size; i++) {
            int r = horizontal ? row : row + i;
            int c = horizontal ? col + i : col;

            if (r >= ROWS || c >= COLS || grid[r][c].hasShip()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Places a ship on the board starting at (row, col).
     * @param ship the Ship to place
     * @param row starting row
     * @param col starting column
     * @param horizontal true for horizontal placement
     */
    private void placeShip(Ship ship, int row, int col, boolean horizontal) {
        ship.setPosition(row, col, horizontal);
        for (int i = 0; i < ship.getSize(); i++) {
            int r = horizontal ? row : row + i;
            int c = horizontal ? col + i : col;
            grid[r][c].setShip(ship);
        }
    }

    /**
     * @param row row index
     * @param col column index
     * @return the Cell at the given position
     */
    public Cell getCell(int row, int col) {
        return grid[row][col];
    }

    /**
     * @return true if all ships on the board are sunk
     */
    public boolean allShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }

    /**
     * @return the list of ships on this board
     */
    public List<Ship> getShips() {
        return ships;
    }

    /**
     * Resets the board: clears all cells and removes ships.
     */
    public void reset() {
        ships.clear();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                grid[r][c].reset();
            }
        }
    }
}