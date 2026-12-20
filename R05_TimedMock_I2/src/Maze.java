public class Maze {
    final int rows, cols;
    // TODO A1. Declare separate wall and temporary mark arrays.

    public Maze(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        // TODO A1. Reject invalid dimensions and allocate the arrays.
    }

    public boolean isWall(int row, int col) {
        // TODO A1
        return false;
    }

    public void setWall(int row, int col, boolean wall) {
        // TODO A1
    }

    public boolean hasPath(int row, int col) {
        // TODO A2. Recursive four-neighbour search.
        return false;
    }
}
