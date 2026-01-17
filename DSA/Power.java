public class Power{
    public static void main(String args[]){
        int x=2;
        int n=10;
        int res=pwr(x,n);
        System.out.println("power of "+x+" to the "+n+" is "+res);

    }
    public static int pwr(int x,int n){
        if(n==0){
            return 1;
        }
        return x*pwr(x,n-1);
    }
}