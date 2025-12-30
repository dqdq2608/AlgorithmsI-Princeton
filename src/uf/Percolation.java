package uf;

import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private boolean[][] grid;
    private final int topVirtual;   //Virtual root on top
    private final int bottomVirtual;    //Virtual root at bottom
    private final WeightedQuickUnionUF uf;
    private int openSitesCount;
    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n){
        if (n <= 0) throw new IllegalArgumentException();
        // Create n-by-n grid
        this.grid = new boolean[n][n];
        this.openSitesCount = 0;

        // Map n-by-n grid to uf arr
        this.uf = new WeightedQuickUnionUF(n * n + 2);
        this.topVirtual = n * n;
        this.bottomVirtual = n * n + 1;
    }

    // Map grid's position to uf arr
    private int getIndex (int row, int col){
        return (row - 1) * grid.length + (col - 1);
    }

    // Check if site is invalid
    private boolean isInvalid (int row, int col){
        return row < 1 || row > grid.length || col < 1 || col > grid.length;
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col){
        if (isInvalid(row, col))
            throw new IllegalArgumentException();
        if (isOpen(row, col))
            return;

        grid[row - 1][col - 1] = true;
        openSitesCount++;

        int curIndex = getIndex(row, col);
        // If row = 1 then connect to Virtual root on top
        if (row == 1)
            uf.union(curIndex, topVirtual);
        // If row = n then connect to Virtual root at bottom
        if (row == grid.length)
            uf.union(curIndex, bottomVirtual);

        // Connect open site to neighbors
        int[][] neighbors = {{row - 1, col}, {row + 1, col}, {row, col - 1}, {row, col + 1}};
        for (int[] neighbor : neighbors)
        {
            int r = neighbor[0];
            int c = neighbor[1];
            if (!isInvalid(r, c) && isOpen(r, c))
                uf.union(curIndex, getIndex(r, c));

        }
    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col){
        if (isInvalid(row, col))
            throw new IllegalArgumentException();
        return grid[row - 1][col - 1];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col){
        if (isInvalid(row, col))
            throw new IllegalArgumentException();
        return isOpen(row, col) && (uf.find(getIndex(row, col)) == uf.find(topVirtual));
    }

    // returns the number of open sites
    public int numberOfOpenSites(){
        return openSitesCount;
    }

    // does the system percolate?
    public boolean percolates(){
        return uf.find(topVirtual) == uf.find(bottomVirtual);
    }

    // test client (optional)
    public static void main(String[] args){
        int n = 3;
        Percolation p = new Percolation(n);
        
        System.out.println("--- Check init ---");
        System.out.println("Init open sites: " + p.numberOfOpenSites()); // Kỳ vọng: 0

        System.out.println("\n--- Start opening ---");
        // Mở một đường thẳng từ trên xuống dưới ở cột 2
        System.out.println("Open (1, 2)");
        p.open(1, 2);
        System.out.println("Open (2, 2)");
        p.open(2, 2);
        System.out.println("Open(3, 2)");
        p.open(3, 2);

        System.out.println("\n--- Result ---");
        System.out.println("Opened sites: " + p.numberOfOpenSites()); // Kỳ vọng: 3
        System.out.println("Is site (2, 2) opened? " + p.isOpen(2, 2)); // Kỳ vọng: true
        System.out.println("Is system percolated? " + p.percolates()); // Kỳ vọng: true

        // Kiểm tra ngoại lệ (validate)
        try {
            System.out.println("\n--- Check exceptions ---");
            p.open(0, 2); // Dòng này sẽ gây lỗi
        } catch (IllegalArgumentException e) {
            System.out.println("Exceptions: row < 1");
        }
    }
}
