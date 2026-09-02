import java.util.*;
public class numb_trianle{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a row number :");
        int c = sc.nextInt();
        for(int i =1; i<=c; i++){
            for(int j=1; j<=i; j++){
                System.out.print( i + " ");
            }
            System.out.println();
        }

    }
}