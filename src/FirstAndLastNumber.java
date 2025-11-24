public class FirstAndLastNumber {
    public static void main(String[] args) {

    }
    public int[] searchRange(int[] nums, int target) {

        int[] ans = {-1, -1};
// check for first occurrence if target first
        int start = search(nums, target, true);
        int end = search(nums, target, false);

        ans[0] = start;
        ans[1] = end;
        return ans;
    }


//    this function just returns the index value of target
    int search(int[] nums,int target,boolean FindStartIndex){
        int start = 0;
        int end = nums.length -1;

        int ans = -1;
// check for first occurrence if target first
        while (start <= end) {
            //find the middle element
//            int mid = (start + end) / 2;//might be possible that (start + end) exceeds the range of integer
            int mid = start + (end - start) / 2;

            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
                //potential answer found
                ans = mid;
                if (FindStartIndex){
                    end = mid -1;
                }else {
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}
