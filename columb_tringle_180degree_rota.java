import java.util.*;
public class columb_tringle_180degree_rota{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a row number :");
        int s = sc.nextInt();
        for(int i=1; i<=s; i++){
            for(int j =1; j<=s-i; j++){
                System.out.print(" ");
            }
            for(int j =1; j<=i; j++){
                System.out.print(j+"");
            }
            System.out.println();

        }
    }
}