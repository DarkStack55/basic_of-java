import java.util.Scanner;
public class side_of_triangle {
    public static void main(String arg[]){
        System.out.println("enter 1st side of triangle :");
        Scanner dc = new Scanner(System.in);
        int x = dc . nextInt();
        System.out.println("enter 2nd side of triangle :");
        int y = dc.nextInt();
        System.out.println("enter 3rd side of triangle :");
        int z = dc.nextInt();
        if(x+y>=z && y+z>=x && z+x>=y){
            System.out.println("wow grate work these are the side of triangle ");
        }
	else{
		System.out.println("OPPS!! conditions not satisfied");
	}
    }
}
