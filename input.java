import java.util.Scanner;
public class input{
    public static void main(String arg[]) {
        System.out.println("enter a number :");
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int dc = x *x;
        System.out.println("the squire of number is :"+dc);
    }
}