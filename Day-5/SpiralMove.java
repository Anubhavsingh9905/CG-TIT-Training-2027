
public class SpiralMove{

    public static void main(String args[]){

        int arr[][] = {{1,2,3}, {4,5,6}, {7,8,9}};

        int topr = 0, leftc = 0, bottomr = arr.length-1, rightc = arr[0].length-1;

        while(topr <= bottomr && leftc <= rightc){
            for(int i = leftc; i <= rightc; i++){
                System.out.print(arr[topr][i] + " ");
            }

            topr++;

            for(int i = topr; i <= bottomr; i++){
                System.out.print(arr[i][rightc] + " ");
            }

            rightc--;

            for(int i = rightc; i >= leftc; i--){
                System.out.print(arr[bottomr][i] + " ");
            }

            bottomr--;

            for(int i = bottomr; i >= topr; i--){
                System.out.print(arr[i][leftc] + " ");
            }

            leftc++;
        }
        
    }
}