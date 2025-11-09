public class swap {
    public static void main(String[] args) {
        
        int a, b, temp;

        a=10;
        b=12;

        System.out.println("Before swapping we have : a, b = " + a + " , " + b);

        temp=a;
        a=b;
        b=temp;

        System.out.println("After swapping the result is : a, b = " + a + " , " + b);
    }
}
