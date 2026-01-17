public class Soad {
    //sum of all digits of a number
    public static void main(String args[]){
        int n = 5321;
        int res = sum(n);
        System.out.println("sum of all digits"+res);
    }
    public static int sum(int n){
        if(n == 0){
            return 0;
        }
        return (n%10)+sum(n/10);
    }
    
}
