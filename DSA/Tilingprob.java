public class Tilingprob{
    public static void main(String args[]){
        int n = 7;
        int ways = countways(0,n);
        System.out.println("total ways "+ways);

    }
    public static int countways(int i, int n){
        if(i==n){
            return 1;
        }
        if(i>n){
            return 0;
        }
        int onestep = countways(i+1,n);
        int twostep = countways(i+2,n);
        return onestep + twostep ;
    }
}