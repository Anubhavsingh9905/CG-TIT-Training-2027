import java.util.Scanner;

public class TrianglePascals {
    
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the row: ");
        int row = sc.nextInt(); 

        int arr[][] = new int[5][5];
        for(int i = 0; i < row; i++){
            
            for(int j = 0; j < i+1; j++){
                if(j == 0){
                    arr[i][j] = 1;
                }
                else if(j == i) arr[i][j] = 1;
                else if(i >= 2){
                    
                    arr[i][j] = arr[i-1][j] + arr[i-1][j-1];
                }

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
