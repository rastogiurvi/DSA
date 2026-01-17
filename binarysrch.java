public class binarysrch {
    public static void main(String[] args) {
        int arr[] = {-18,-12,0,2,3,15,20,25,60,65};
        int target = 25;
        int ans = binarySearching(arr,target);
        System.out.println(ans);
        
    }
    static int binarySearching(int arr[], int target){
        int start = 0;
        int end = arr.length - 1;
        while (start <= end){
            int mid = start + (end - start) / 2;
            if (target < arr[mid]){
                start = mid -1;
            }
            else if (target > arr[mid]){
                start = mid +1;

            }else{
                return mid;
            }
        }
        return -1;
    }
    
}
    