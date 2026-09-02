import java.util.*;
public class loops {

    public static void main(String arg[]){
        System.out.print("enter a positive integer:");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        for(int i=1; i<=x; i++){
            System.out.println(i);
        }
    }
}