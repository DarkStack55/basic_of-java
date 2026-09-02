import java.util.*;
public class row_triang_90degree{
    public static void main(String args[]){
        Scanner sd = new Scanner(System.in);
        System.out.print("enter a row number :");
        int s = sd.nextInt();
        for(int i=s; i>=1; i--){
            for(int j =1; j<=i; j++){
                System.out.print(i +" ");
            }
            System.out.println();
        }
    }
}