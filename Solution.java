import java.util.*;
class Solution {
    public static void main(String args[])
    {
        int numbers[]={2,4,5,6,7,9,10};
        int key=7;
        System.out.println(LinearSearch(numbers,key));

    }
    public static int LinearSearch(int numbers[],int key)
    {
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]==key)
            {
                return i;
            }

        }
        return -1;
    }
    
}
