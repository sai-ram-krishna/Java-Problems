class Largest {
    public static void main(String args[])
    {
        int arr[]={-2,-4,-5,-8,-7,-5,-4,-3,-2,-1,1};
        int large=Integer.MIN_VALUE;
        {
            for(int i=0;i<arr.length;i++)
            {
                if(arr[i]>large)
                {
                    large=arr[i];
                }
            }
        }
        System.out.println(large);
    }
}
