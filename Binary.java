class Binary {
    public static void main(String args[])
    {
        int arr[]={3,5,7,8,9,11,14,17,18,19,20};
        int key=18;
        System.out.println(Search(arr,key));

    }
    public static int Search(int arr[],int key)
    {
        int start=0,end=arr.length;
        while(start<=end)
        {
            int mid=(start+end)/2;
            if(arr[mid]==key)
            {
                return mid;
            }
            if(arr[mid]<key)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }
        }
        return -1;
    }
    
}
