public class Binarysearch{
    public static void main(String args[]){
        int arr[] = {1,3,4,6,9,10,15};
        int key = 9;
        int res = bs(arr,key,0,arr.length-1);
        if(res==-1){
            System.out.println("element not found");
        }
        else{
            System.out.println("element found at index"+ res);
        }

    }
    public static int bs(int arr[],int key,int start,int end){
        if (start>end){
            return -1;
        }
        int mid=(start+end)/2;
        if(arr[mid]==key){
            return mid;
        }
        if(arr[mid]>key){
            return bs(arr,key,start,mid-1);
        }
        else{
            return bs(arr,key,mid+1,end);
        }
    }
}