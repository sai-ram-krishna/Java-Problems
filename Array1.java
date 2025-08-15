import java.util.*;
class Array1 {
    public static void main(String args[]){
        int nums[]={2,3,3,4,3};
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            int count=1;
            for(int j=i+1;j<n;j++)
            {
                if(nums[i]==nums[j])
                {
                    count++;
                }
            }
                if(count>n/2)
                {
                     System.out.println(nums[i]);
                }
        }
    }
        
}
