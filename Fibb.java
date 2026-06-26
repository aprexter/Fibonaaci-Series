package Recursion.FibbonnacciSeries;

public class Fibb {
    public static int  printFibb(int N){
        if(N==1 || N==0){
            return N;
        }
        int x=printFibb(N-1) + printFibb(N-2);
        return x;
    }
    public static void main(String[] args) {
        System.out.println(printFibb(7));
    }
}
