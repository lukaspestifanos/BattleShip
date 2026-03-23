/**
 * Represents a single cell on the 10x10 Battleship board.
 * Each cell has a state (BLANK, HIT, MISS) and may contain a reference to a Ship.
 */
public class Cell {
    private CellState state;
    private Ship ship;
    private int row;
    private int col;

    /**
     * Constructs a blank cell at the given position.
     * @param row row index (0-9)
     * @param col column index (0-9)
     */
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.state = CellState.BLANK;
        this.ship = null;
    }

    /**
     * Fires at this cell. Updates state to HIT or MISS.
     * If a ship occupies this cell, registers a hit on the ship.
     * @return "HIT" or "MISS"
     */
    public String fire() {
        if (ship != null) {
            state = CellState.HIT;
            ship.hit();
            return "HIT";
        } else {
            state = CellState.MISS;
            return "MISS";
        }
    }

    /**
     * Places a ship on this cell.
     * @param ship the Ship to place
     */
    public void setShip(Ship ship) {
        this.ship = ship;
    }

    /**
     * @return the Ship occupying this cell, or null
     */
    public Ship getShip() {
        return ship;
    }

    /**
     * @return true if this cell contains a ship
     */
    public boolean hasShip() {
        return ship != null;
    }

    /**
     * @return true if this cell has been fired upon
     */
    public boolean isFiredUpon() {
        return state != CellState.BLANK;
    }

    public CellState getState() {
        return state;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    /**
     * Resets this cell to BLANK with no ship.
     */
    public void reset() {
        this.state = CellState.BLANK;
        this.ship = null;
    }
}