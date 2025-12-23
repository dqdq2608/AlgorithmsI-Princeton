package uf;

//IMPROVEMENT 1: WEIGHTING
//Class này đang sử dụng trọng số xét theo số lượng node thuộc 1 root (by size)
public class WeightedQU {
    private int[] id;
    private int[] size; //Lưu trữ trọng số cho cây

    public WeightedQU (int N){
        id = new int[N];
        size = new int[N];
        for (int i = 0; i < N; i++){
            id[i] = i;
            size[i] = 1;
        }
    }

    private int root (int i){
        while (i != id[i])
            i = id[i];
        return i;
    }

    public boolean isConnected (int p, int q){
        return root(p) == root(q);
    }

    public void union (int p, int q){
        int rootP = root(p);
        int rootQ = root(q);
        if (rootP == rootQ) return;
        if (size[rootP] < size[rootQ]){
            id[rootP] = rootQ;
            size[rootQ] += size[rootP];
        }else{
            id[rootQ] = rootP;
            size[rootP] += size[rootQ];
        }
    }
}
