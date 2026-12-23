public class DailyProfitBest {
    
    public static void main(String args[]){

        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5};

        int sum = 0, maxSum = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){
            
            sum += arr[i];
            if(sum > maxSum) maxSum = sum;
            if(sum < 0) sum = 0;
        }

        System.out.print(maxSum);
    }
}
