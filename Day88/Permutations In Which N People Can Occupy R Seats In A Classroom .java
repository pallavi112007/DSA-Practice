import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of people: ");
        int x=sc.nextInt();
        System.out.println("Enter number of seats: ");
        int y=sc.nextInt();
        int n=Math.abs(x-y);
        long fact=1;
        long f1=1;
        for(int i=x;i>=1;i--)
        {
            fact*=i;
        }
        for(int j=n;j>=1;j--)
        {
            f1*=j;
        }
        System.out.println(fact/f1);
    }
}
