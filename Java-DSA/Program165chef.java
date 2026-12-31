import java.util.*;


class Program165chef
{
	public static void main (String[] args) throws java.lang.Exception
	{
        // https://www.codechef.com/practice/course/1to2stars/LP1TO201/problems/HOOPS
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of tests user want to check");
		if(sc.hasNextInt()){
		    
		    int T = sc.nextInt();
		    
		    for(int i=0;i<T;i++){
		        
		        int N = sc.nextInt();
		        
		        if(N == 1){
		            System.out.println(1);
		        } else{
		            System.out.println((N / 2) + 1);
		        }
		    }
		}
             sc.close();
	}
}
