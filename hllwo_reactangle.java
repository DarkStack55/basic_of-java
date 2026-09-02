//import java.util.*;
public class hllwo_reqctangle{
    public static void main(String args[]){
        //Scanner sd = new Scanner(System.in);
        //System.out.print("enter a number :");
        int x = 4;
        int n = 5;
        for(int i=1; i<=4; i++){
            for(int j =1; j<=5; j++){
                if(i==1 || i==4 || j==1 || j==5){
                    System.out.print(" * ");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}