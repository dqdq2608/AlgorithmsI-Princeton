package uf;

public class WeightedQU_PC {
    private int[] id;
    private int[] size;

    public WeightedQU_PC (int N){
        id = new int[N];
        size = new int[N];
        for (int i = 0; i < N; i++)
        {
            id[i] = i;
            size[i] = 1;
        }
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
        if (rootP == rootQ)
            return;
        if (size[rootP] < size[rootQ]){
            id[rootP] = rootQ;
            size[rootQ] += size[rootP];
        }else{
            id[rootQ] = rootP;
            size[rootP] += rootQ;
        }
    }
}
