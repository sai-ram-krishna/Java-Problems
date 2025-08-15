 class Swap {

    public static void main(String args[])
    {
      int a=10;
      int b=16;
      func(a,b);
      System.out.println("Before Swapping ");
      System.out.println("a is "+a);
      System.out.println("b is "+b);
    }
    public static void func(int a,int b)
    {
     int temp=a;
     a=b;
     b=temp;
     System.out.println("After Swapping");
     System.out.println("a is "+a);
     System.out.println("b is "+b);
    }
  
}
