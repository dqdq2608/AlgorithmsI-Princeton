package uf;

//IMPROVEMENT 2: PATH COMPRESSION (FULLY PATH COMPRESSION)
public class FullyPCQU {
        private int[] id;

    public FullyPCQU (int N){
        id = new int[N];
        for (int i = 0; i < N; i++)
            id[i] = i;
    }

    private int root (int i){
        if (i == id[i])
            return i;
        return id[i] = root(id[i]);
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
