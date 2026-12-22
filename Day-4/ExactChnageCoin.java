import java.util.Scanner;

public class ExactChnageCoin {
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int amount = sc.nextInt();
        int fair = sc.nextInt();

        int arr[] = {500, 200, 100, 50, 10, 5, 2, 1};


        amount -= fair;
        if(amount > 0){

            for(int i = 0; i < 8; i++){
                if(amount/arr[i] != 0){
                    System.out.print(arr[i] + " -> " + amount/arr[i] + " | ");
                    amount = amount%arr[i];
                }
            }
        }

        sc.close();
    }
}
