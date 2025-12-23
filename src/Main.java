import uf.WeightedQU_PC;

public class Main{
    public static void main (String[] args){
        WeightedQU_PC uf = new WeightedQU_PC(10);
        uf.union(3, 4);
        uf.union(2, 9);
        uf.union(4, 9);
        uf.union(5, 6);
        uf.union(9, 6);
        System.out.println(uf.isConnected(9, 6));
    }
}