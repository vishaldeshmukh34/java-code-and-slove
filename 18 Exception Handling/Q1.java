import java.util.Scanner;

public class Q1 {
   //Q1] Accept 2 number from the user and print their division . handle the exception appropriately .
    public static void main(String[] args) {
        
   Scanner sc = new Scanner(System.in);

   System.out.println("Enter The 1St Number :- ");
   int a = sc.nextInt();
   
   System.out.println("Enter The 2St Number :- ");
   int b = sc.nextInt();

   try {
    System.out.println("A / B = " + a/b);
   } catch (Exception e) {
    System.out.println("infinity");
   }

   

    }
}