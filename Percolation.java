import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private static final int TOP_NODE = 0;
    private int numberOfOpenSites = 0;
    private int bottomNode;
    private boolean[][] grid;
    private WeightedQuickUnionUF uf;
    private WeightedQuickUnionUF unconnectedUF;

    public Percolation(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Cannot construct Percolation!");
        }
        bottomNode = (n * n + 1);
        grid = new boolean[n][n];
        uf = new WeightedQuickUnionUF((n * n + 2));
        unconnectedUF = new WeightedQuickUnionUF((n * n + 1));
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        validate(row, col);
        if (!grid[row - 1][col - 1]) {
            grid[row - 1][col - 1] = true;
            numberOfOpenSites++;
        }

        if (row == 1) {
            uf.union(getIndex(row, col), TOP_NODE);
            unconnectedUF.union(getIndex(row, col), TOP_NODE);
        }
        if (row == grid.length) {
            uf.union(getIndex(row, col), bottomNode);
        }
        if (row > 1 && isOpen(row - 1, col)) {
            uf.union(getIndex(row, col), getIndex(row - 1, col));
            unconnectedUF.union(getIndex(row, col), getIndex(row - 1, col));
        }
        if (row < grid.length && isOpen(row + 1, col)) {
            uf.union(getIndex(row, col), getIndex(row + 1, col));
            unconnectedUF.union(getIndex(row, col), getIndex(row + 1, col));
        }
        if (col > 1 && isOpen(row, col - 1)) {
            uf.union(getIndex(row, col), getIndex(row, col - 1));
            unconnectedUF.union(getIndex(row, col), getIndex(row, col - 1));
        }
        if (col < grid[0].length && isOpen(row, col + 1)) {
            uf.union(getIndex(row, col), getIndex(row, col + 1));
            unconnectedUF.union(getIndex(row, col), getIndex(row, col + 1));
        }
    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        validate(row, col);
        return grid[row - 1][col - 1];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        validate(row, col);
        if (uf.find(getIndex(row, col)) == uf.find(TOP_NODE)) {
            if (unconnectedUF.find(getIndex(row, col)) == unconnectedUF.find(TOP_NODE)) {
                return true;
            }
        }
        return false;
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return numberOfOpenSites;
    }

    // does the system percolate?
    public boolean percolates() {
        if (uf.find(TOP_NODE) == uf.find(bottomNode)) {
            return true;
        }
        return false;
    }

    private int getIndex(int row, int col) {
        return (((row - 1) * grid[0].length) + col);
    }

    private void validate(int row, int col) {
        if (row < 1 || row > grid.length || col < 1 || col > grid[0].length) {
            throw new IllegalArgumentException("Asked to Open Invalid Grid Index");
        }
    }

}