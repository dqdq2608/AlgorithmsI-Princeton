package uf;

public class QuickFindUF{
    private int[] id;

    // Hàm khởi tạo mảng
    public QuickFindUF (int N){
        id = new int[N];
        for (int i = 0; i < N; i++)
            id[i] = i;
    }

    // Hàm connected
    public boolean isConnected (int p, int q){
        return id[p] == id[q] ? true : false;
    }

    // Hàm union
    public void union (int p, int q){
        int pid = id[p];
        int qid = id[q];
        for (int i = 0; i < id.length; i++)
            if (id[i] == pid) id[i] = qid;
    }
}