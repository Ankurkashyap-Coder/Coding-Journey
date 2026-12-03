import java.util.*;


class Program156chef
{
	public static void main (String[] args) throws java.lang.Exception
	{
        // https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/HS08TEST
	    double result = 0.0;
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Amount to be withdrawl");
         int X = sc.nextInt();
         System.out.println("Enter the balance of the bank Account");
         double Y = sc.nextDouble();
         
         if(X % 5 == 0 && Y >= X + 0.50){
             result = Y - X - 0.50;
             System.out.println("The balance left after withdrawl is :");
             System.out.printf("%.2f" , result);
         }
         else{
            System.out.println("Impossible to withdraw");
             System.out.printf("%.2f" , Y);
         }
        sc.close(); 
	}
}
