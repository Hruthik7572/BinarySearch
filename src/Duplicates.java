import java.util.Arrays;

public class Duplicates {
    static void main(String[] args) {
        int[] arr = {5,2,6,5,3};
        Arrays.sort(arr);
        int j = 0;
        System.out.println(arr[j]);
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=arr[j]) {
                j++;
                arr[j] = arr[i];

            }
        }
// creating array with unique elements
        int[] res = new int[j+1];
        System.arraycopy(arr, 0, res, 0, j + 1);
//        for (int i = 0; i <= j ; i++) {
//            res[i] = arr[i];
//        }
        System.out.println(Arrays.toString(res));
        System.out.println(arr.length);
        System.out.println(res.length);
    }
}
