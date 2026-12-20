import java.awt.Point;
import java.util.ArrayList;

public class Maze {
    private final int rows, cols;
    private final boolean[][] occupied, visited;
    public Maze(int rows, int cols) {
        if (rows < 1 || cols < 1) throw new IllegalArgumentException();
        this.rows = rows; this.cols = cols;
        occupied = new boolean[rows][cols];
        visited = new boolean[rows][cols];
    }
    public int rows() { return rows; }
    public int cols() { return cols; }
    public void setWall(int r, int c, boolean wall) { occupied[r][c] = wall; }
    public boolean isWall(int r, int c) { return occupied[r][c]; }
    private boolean blocked(int r, int c) {
        // TODO 1: bounds, occupied, visited (in that order)
        return true;
    }
    private boolean goal(int r, int c) {
        // TODO 2: bottom-right cell
        return false;
    }
    public boolean hasPath(int r, int c) {
        // TODO 3: recursive reachability; restore marks on return
        return false;
    }
    public ArrayList<Point> findOnePath(int r, int c) {
        ArrayList<Point> path = new ArrayList<>();
        // TODO 4: call first and return the surviving route
        return path;
    }
    private boolean first(int r, int c, ArrayList<Point> path) {
        // TODO 4: recursively preserve only the successful route
        return false;
    }
    public int countPaths(int r, int c) {
        // TODO 5: count every simple path
        return 0;
    }
    public ArrayList<ArrayList<Point>> findAllPaths(int r, int c) {
        ArrayList<ArrayList<Point>> all = new ArrayList<>();
        // TODO 6: call collect with a fresh working path
        return all;
    }
    private void collect(int r, int c, ArrayList<Point> path, ArrayList<ArrayList<Point>> all) {
        // TODO 6: save an independent snapshot at each goal
    }
}
