package functions;

import java.util.*; 

public class multiplication {
    public static int multiply(int n, int m){
        int p = n * m;
        return p;
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the value of a : ");
        int a = sc.nextInt();
        System.out.println("enter the value of b : ");
        int b= sc.nextInt();
        int product = multiply(a , b);
        System.out.println("the product of a and b is : " + product);
        sc.close();
    }
}
