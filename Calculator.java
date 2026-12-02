package Calc;
import java.util.*;
public class calculator {
  public static void main(String arg[]) {
    int n1 , n2 , choice ;
    do {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter n1 and n2");
      n1 = sc.nextInt();
      n2 = sc.nextInt();
      System.out.println("Enter choice of operation");
      choice = sc.nextInt();
      switch(choice) {
        case 1:
        System.out.println("addition is = "+(n1+n2));
        break;
        case 2:
        System.out.println("Subtraction is = "+(n1-n2));
        break;
        case 3:
        System.out.println("multiplication = "+(n1*n2));
        break;
        case 4:
        System.out.println("addition is = "+(n1/n2));
        break;
        default:
        System.out.println("invalide input");
      }
    }
    while(choice<5) ;
  }
}
