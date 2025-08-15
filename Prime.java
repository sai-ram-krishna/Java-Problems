import java.util.*;
class Prime {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number : ");
        int n=sc.nextInt();
        if(n<=1)
        {
          System.out.println("Not a prime Number");
        }
        if(n==2){
            System.out.println("Prime Number");
        }
        for(int i=2;i<=n-1;i++)
        {
            if(n%i==0)
            {
                System.out.println(" Not a Prime Number");
                break;
            }
            else
            {
                System.out.println("Prime Number");
                break;
            }
        }
    }
    
}
