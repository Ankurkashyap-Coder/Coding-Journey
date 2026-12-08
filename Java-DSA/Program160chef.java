import java.util.*;


class Program160chef
{
	public static void main (String[] args) throws java.lang.Exception
	{
        // https://www.codechef.com/DSAMONDAY032/problems/CHDATA
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount of coin");
		int F = sc.nextInt();
        
		int C = sc.nextInt();
       
		int G = sc.nextInt();
		
		if((C * G) > F){
		    System.out.println("A");
		}
           else if((C * G) < F){
               System.out.println("B");
           }
           else{
               System.out.println("EQUAL");
           }
           sc.close();
	}
}
