import java.util.*;
public class colomb_tring_90degree{
    public static void main(String args[]){
        Scanner sd = new Scanner(System.in);
        System.out.print("enter a row number :");
        int s = sd.nextInt();
        for(int i=s; i>=1; i--){
            for(int j =1; j<=i; j++){
                System.out.print(j +" ");
            }
            System.out.println();
        }
    }
}