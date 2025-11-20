import java.util.Scanner;
//Q2] Accept name of user  . also a number from the user . print the character in the name at given index . handle the excetion appropriately .
public class Q2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Name Of User :-  ");
        String name = sc.next();
        
        System.out.println("Enter The Number Of User :-  ");
        int number = sc.nextInt();
        
       try {
        System.out.println(name.charAt(number));
       } catch (Exception e) {
        System.out.println("Wrong index");
       }
    }
}