import java.util.*;
public class reactangle{
    public static void main(String arg[]){
        Scanner dc =new Scanner(System.in);
        System.out.println("enter a number :");
        int x = dc.nextInt();
        System.out.println("enter a second number :");
        int y = dc.nextInt();
        for(int i = 1; i<=x; i++){  // row number is > number of columbes 
            for(int j =1; j<=y; j++){
                System.out.print(" * ");
            }
            System.out.println(); 
        }
        
    }
}