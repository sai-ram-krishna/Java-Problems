 import java.util.*;
 class Rectangle {
    public static void hollow_Rectangle(int rows,int columns)
    {
        for(int i=1;i<=rows;i++) // outer loop for rows
        {
           for (int j=1;j<=columns;j++) // inner loop for columns
           {
             if(i==1 || i==rows || j==1 || j==columns)
             {
                System.out.print("*");
             }
             else
              System.out.print(" ");
           }
           System.out.println();
        }
    }
    public static void main(String args[])
    {
        hollow_Rectangle(10,5);
    }
    
}
