import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;

public class PercolationStats {
    private static final double CONFIDENCE_MULTIPLICANT = 1.96;
    private int numTrials;
    private double[] thresholds;

    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) {
            throw new IllegalArgumentException("Cannot construct PercolationStats!");
        }
        double gridSize = n * n;
        numTrials = trials;
        thresholds = new double[trials];

        for (int t = 0; t < trials; t++) {
            Percolation simulation = new Percolation(n);
            while (!simulation.percolates()) {
                int siteRow = StdRandom.uniformInt(1, n + 1);
                int siteCol = StdRandom.uniformInt(1, n + 1);
                if (simulation.isOpen(siteRow, siteCol)) continue;

                simulation.open(siteRow, siteCol);
            }
            thresholds[t] = (((double) simulation.numberOfOpenSites()) / gridSize);
        }
    }

    // sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(thresholds);
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(thresholds);
    }

    // low endpoint of 95% confidence interval
    public double confidenceLo() {
        return (this.mean() - ((CONFIDENCE_MULTIPLICANT * this.stddev()) / Math.sqrt(numTrials)));
    }

    // high endpoint of 95% confidence interval
    public double confidenceHi() {
        return (this.mean() + ((CONFIDENCE_MULTIPLICANT * this.stddev()) / Math.sqrt(numTrials)));
    }

    // test client (see below)
    public static void main(String[] args) {
        if (args.length < 2) {
            throw new IllegalArgumentException("Invalid number of cli arguments!");
        }
        PercolationStats stats = new PercolationStats(Integer.parseInt(args[0]),
                                                      Integer.parseInt(args[1]));

        System.out.println("mean                    = " + stats.mean());
        System.out.println("stddev                  = " + stats.stddev());
        System.out.println(
                "95% confidence interval = [" + stats.confidenceLo() + ", " + stats.confidenceHi()
                        + "]");
    }
}
