public class Sortarr{
    public static void main(String args[]){
        int arr[] = {1,2,3,4,6};
        boolean res = sort(arr,1);
        System.out.println(res);

    }
    public static boolean sort(int arr[],int index){
        if(index>arr.length-1){
            return true;
        }
        if(arr[index]<arr[index-1]){
            return false;
        }else{
           return sort(arr, index+1);
        }
    }
}