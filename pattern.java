import java.util.*;
public class pattern {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number :");
        int x = sc.nextInt();
        for(int i =1; i<=x; i++){
            for(int j = 1; j<=x; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}