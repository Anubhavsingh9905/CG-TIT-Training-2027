public class SaddlePoint {
    public static void main(String[] args) {
        int arr[][] = {{9,7,8}, {9,11,13}, {15,16,17}};

        int maxValue = 0;
        for(int i = 0; i < arr.length; i++){
            int minValue = Integer.MAX_VALUE;
            for(int j = 0; j < arr[0].length; j++){
                minValue = Math.min(minValue, arr[i][j]);
            }

            maxValue = Math.max(maxValue, minValue);
        }

        System.out.println(maxValue);
    }
}
