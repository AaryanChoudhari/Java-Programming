import java.util.Scanner; 
public class Array { 
    public static void main(String []args){ 
        int n; 
        int evencount = 0; 
        int oddcount = 0 ; 
        Scanner sc=new Scanner(System.in); 
        System.out.println("Enter the no of element you needs to accept"); 
        n = sc.nextInt(); 
        int counter[] = new int[n]; 
       System.out.println("Enter required nos: "); 
                for(int i=0 ; i<n ; i++) { 
                    counter[i]=sc.nextInt(); 
                    if(counter[i]%2==0) { 
                        evencount++; 
                    } 
                    else { 
                        oddcount++; 
                    } 
                } 
        System.out.println("Even numbers = "+ evencount); 
        System.out.println("odd numbers = "+ oddcount); 
         
    } 
}
