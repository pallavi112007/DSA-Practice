
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number: ");
        int x1=sc.nextInt();
        System.out.println("Enter first number: ");
        int y1=sc.nextInt();
        System.out.println("Enter second number: ");
        int x2=sc.nextInt();
        System.out.println("Enter second number: ");
        int y2=sc.nextInt();
        int x3=(x1*y2)+(x2*y1);
        int y3=(y1*y2);
        int n=0;
        int m=Math.min(x3,y3);
        for(int i=1;i<=m;i++)
            {
                if(x3%i==0 && y3%i==0)
                {
                    n=i;
                }
            }
        int n1=x3/n;
        int n2=y3/n;
        System.out.println(n1+"/"+n2);
    }
}
