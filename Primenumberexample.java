import java.util.Scanner;
public class Primenumberexample {
    public static void main(String[] args) {
        int i;
        boolean isprime=true;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int num=sc.nextInt();
        if(num<=1)
        {
            isprime=false;
        }
        else{

            for(i=2;i<num/2;i++)
            {
                if(num%i==0)
                {
                    isprime=false;
                }
                break;
            }
        }
        if(isprime)
        {
            System.out.println("is prime number");
        }
        else{
            System.out.println("is not a prime number");

        }
    }
    
}
