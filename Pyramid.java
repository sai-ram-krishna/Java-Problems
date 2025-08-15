import java.util.*;
class Pyramid {
    public static void half_pyramid(int n)
    {
        for(int i=1;i<=n;i++) // outer loop for rows
        {
           for(int j=1;j<=n-i;j++) // inner loop for spaces
           {
            System.out.print(" ");
           }
            for(int j=1;j<=i;j++) // inner loop for stars
            {
                System.out.print("*");
            }
            System.out.println();
        }
        
        
    }
    public static void main(String args[])
    {
    half_pyramid(5);
    }
}
    

