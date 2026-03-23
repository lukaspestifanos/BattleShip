/**
 * Represents a single ship on the Battleship board.
 * Tracks size, position, orientation, and hit count.
 */
public class Ship {
    private int size;
    private int hits;
    private int startRow;
    private int startCol;
    private boolean horizontal;

    /**
     * Constructs a Ship with the given size.
     * @param size number of cells the ship occupies (2-5)
     */
    public Ship(int size) {
        this.size = size;
        this.hits = 0;
        this.startRow = -1;
        this.startCol = -1;
        this.horizontal = true;
    }

    /**
     * Sets the position and orientation of the ship on the board.
     * @param row starting row
     * @param col starting column
     * @param horizontal true if placed horizontally, false if vertical
     */
    public void setPosition(int row, int col, boolean horizontal) {
        this.startRow = row;
        this.startCol = col;
        this.horizontal = horizontal;
    }

    /**
     * Registers a hit on this ship.
     */
    public void hit() {
        hits++;
    }

    /**
     * @return true if all cells of this ship have been hit
     */
    public boolean isSunk() {
        return hits >= size;
    }

    public int getSize() {
        return size;
    }

    public int getHits() {
        return hits;
    }

    public int getStartRow() {
        return startRow;
    }

    public int getStartCol() {
        return startCol;
    }

    public boolean isHorizontal() {
        return horizontal;
    }

    @Override
    public String toString() {
        return "Ship[size=" + size + ", hits=" + hits + ", sunk=" + isSunk() + "]";
    }
}