import java.util.*;
class Spiral {
    public static void main(String args[])
    {
        int matrix[][]=new int[4][4];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix.length;j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }
        int startrow=0;
        int endrow=matrix.length-1;
        int startcol=0;
        int endcol=matrix[0].length-1;
        while(startrow<=endrow && startcol<=endcol)
        {
            // printing top row
            for(int j=startrow;j<=endcol;j++)
            {
                System.out.print(matrix[startrow][j] + " ");
            }
            // printing right column
            for(int i=startrow+1;i<=endrow;i++)
            {
                System.out.print(matrix[i][endcol] + " "); 
            }
            // printing down row
            for(int k=endrow-1;k>=startcol;k--)
            {
                System.out.print(matrix[endrow][k]+ " ");
            }
            // printing the left column
            for(int m=endrow-1;m>=startrow+1;m--)
            {
                System.out.print(matrix[m][startcol] + " ");
            }
        
        startrow++;
        startcol++;
        endrow--;
        endcol--;
    
        }
        sc.close();

    }
    
}
