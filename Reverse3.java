class Reverse3 {
    public static void main(String args[])
    {
        int arr[]={3,4,5,5,6,6,7,7,9,1,2,4,5,5};
        int n=arr.length;
        for(int i=n-1;i>=0;i--)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
