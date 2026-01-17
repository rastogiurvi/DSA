public class Linearsearch{
    public static void main(String args[]){
        int arr[]={2,4,6,8,10};
        int key = 8;
        int index = search(arr,key,0);
        System.out.println("element found at "+ index);
    }
    public static int search(int arr[] ,int key,int index){
        if(index == arr.length){
            return -1;
        }
        if(arr[index] == key){
            return index;
        }
        return search(arr,key,index+1);
    }
}