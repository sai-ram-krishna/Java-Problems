class Reverse {
    public static void main(String args[]){
        int n=18122004;
        int rem;
        while(n>0)
        {
            rem=n%10;
            System.out.print(rem);
            n=n/10; 
        }
        System.out.println();
    }
}
