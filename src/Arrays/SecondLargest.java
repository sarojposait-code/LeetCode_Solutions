package Arrays;

public class SecondLargest {
    public static int getSecondLargest(int[] arr) {
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                smax = max;
                max = arr[i];
            }
            else if(arr[i] > smax && arr[i] != max){
                smax = arr[i];
            }
        }

        return smax == Integer.MIN_VALUE ? -1 : smax;
    }

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};

        int ans = getSecondLargest(nums);
        System.out.println(ans);
    }
}

//// one iteration methode.......
//// normal methode use two for loop