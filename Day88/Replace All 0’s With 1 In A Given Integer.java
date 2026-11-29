
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=1;
        int num=0;
        while(n!=0)
        {
           int digit=n%10;
           if(digit==0)
           {
               num+=1*i;
           }
           else
           {
               num+=digit*i;
           }
           n=n/10;
           i=i*10;
        }
        System.out.println(num);
    }
}
