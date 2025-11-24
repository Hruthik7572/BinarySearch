public class Floor {
    public static void main(String[] args) {
        int[] arr = {-18, -14, -4, 0, 2, 3, 4, 15, 16, 18, 22, 45, 89};
        int target = 17;
        int ans = floor(arr,target);
        System.out.println(ans);
    }
    //return the index greatest no. <= target

    static  int floor(int[] arr, int target){
         /*but what if the target  is greater than the greatest number in the array
    then,No Ceiling  */
        if(target > arr[arr.length - 1]){
            return  - 1;
        }
        int start = 0;
        int end = arr.length -1;

        while (start <= end){
            //find the middle element
//            int mid = (start + end) / 2;//might be possible that (start + end) exceeds the range of integer
            int mid = start + (end - start) /2 ;

            if(target < arr[mid]){
                end = mid -1;
            }else if(target > arr[mid]){
                start = mid + 1;
            }else {
                //answer found
                return mid;
            }
        }
        return end;
    }
}
