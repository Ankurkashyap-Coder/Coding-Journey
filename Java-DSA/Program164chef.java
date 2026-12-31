import java.util.*;


class Program164chef
{
	public static void main (String[] args) throws java.lang.Exception
	{
        // https://www.codechef.com/practice/course/1to2stars/LP1TO201/problems/VDATES
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of tests you want to check");
		if(sc.hasNextInt()){
		    int T = sc.nextInt();
		    
		    for(int i=0;i<T;i++){
		        
		        int D = sc.nextInt();
		        int L = sc.nextInt();
		        int R = sc.nextInt();
		         
		         if(D > L && D > R){
		            System.out.println("Too Late"); 
		    } else if(D < L && D < R){
		        System.out.println("Too Early");
		    }
		    else{
		        System.out.println("Take second dose now");
		    }
		}
		}
       sc.close();
       
	}
}
