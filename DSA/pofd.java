public class pofd {
    //product of all digits of a number
    public static void main(String args[]){
        int n = 2369;
        int res = prod(n);
        System.out.println("product of all digits "+res);
    }
    public static int prod(int n){
        if(n == 0){
            return 1;
        }
        return (n%10)*prod(n/10);
    }
    
}

    
