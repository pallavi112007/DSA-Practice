import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of people: ");
        int x=sc.nextInt();
        long n=((x-1)*x)/2;
        System.out.println(n);
    }
}
