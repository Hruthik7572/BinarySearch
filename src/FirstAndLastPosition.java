public class FirstAndLastPosition {
    public int[] searchRange(int[] nums, int target) {

        int[] ans = {-1, -1};

            //check for first occurrence of the target first
        ans[0] = search(nums, target, true);
        if (ans[0]!= -1){
            ans[1] = search(nums, target, false);
        }




        return ans;
    }

    //this function just returns the index value of what we are searching or th target
    int search(int[] nums, int target, boolean FindStartIndex){
        int ans = - 1;
        int start = 0;
        int end = nums.length -1;

        while (start <= end){
            //find the middle element
//            int mid = (start + end) / 2;//might be possible that (start + end) exceeds the range of integer
            int mid = start + (end - start) /2 ;

            if(target < nums[mid]){
                end = mid -1;
            }else if(target > nums[mid]){
                start = mid + 1;
            }else {
                //potential answer found
                ans = mid;
                if (FindStartIndex){
                    end = mid-1;
                }else{
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}
