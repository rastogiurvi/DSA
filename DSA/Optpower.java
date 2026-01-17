public class Optpower{
    public static void main (String args[]){
        int x = 5;
        int n = 15;
        int res= optimised(x,n);
        System.out.println("power of "+x+" to the "+n+" is "+res);

    }
    public static int optimised(int x,int n){
        if(n==0){
            return 1;
        }
        //int halfpower = optimised(x,n/2)*optimised(x,n/2);
        int halfpower = optimised(x,n/2);
        int halfsq = halfpower*halfpower;
        if(n%2 != 0){
            return halfsq*x;
        }
        return halfsq;
    }
}