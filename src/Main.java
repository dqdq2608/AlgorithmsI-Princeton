import uf.QuickFindUF;

public class Main{
    public static void main (String[] args){
        QuickFindUF uf = new QuickFindUF (10);
        uf.union(1, 2);
        System.out.println(uf.isConnected(1, 2));
    }
}