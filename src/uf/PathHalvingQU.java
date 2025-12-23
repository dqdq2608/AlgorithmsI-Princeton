package uf;

//IMPROVEMENT 2: PATH COMPRESSION (PATH HALVING)
public class PathHalvingQU {
    private int[] id;

    public PathHalvingQU (int N){
        id = new int[N];
        for (int i = 0; i < N; i++)
            id[i] = i;
    }

    private int root (int i){
        while (i != id[i]) {
            id[i] = id[id[i]];
            i = id[i];
        }
        return i;
    }

    public boolean isConnected (int p, int q){
        return root(p) == root(q);
    }

    public void union (int p, int q){
        int rootP = root(p);
        int rootQ = root(q);
        id[rootP] = rootQ;
    }
}
