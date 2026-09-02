import java.util.*;
public class even{
    public static void main(String args[]){
        Scanner sd = new Scanner(System.in);
        System.out.print("enter a number :");
        int x = sd.nextInt();
        for(int i =1; i<=x; i++){
            if(i%2==0){
                System.out.println(i);
            }
        }

    }
}