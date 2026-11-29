import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        if(x>=0 && y>=0)
        {
            System.out.println("First section");
        }
        else if(x<0 && y>=0)
        {
            System.out.println("Second section");
        }
        else if(x<0 && y<0)
        {
            System.out.println("Third section");
        }
        else
        {
            System.out.println("fourth section");
        }
    }
}
