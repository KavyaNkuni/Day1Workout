class Swap{
    public static void main(String[]args){
        int a = 10;
        int b = 20;
        System.out.println("Values Before Swapping:");
        System.out.println("a= "+a);
        System.out.println("b= "+b);
        a = b + a; //30
        b = a - b;//10
        a = a - b;
        System.out.println("Values After Swapping:");
        System.out.println("a= "+a);
        System.out.println("b= "+b);  
    }
}