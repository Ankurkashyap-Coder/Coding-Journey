import java.util.*;


class Program167chef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	        Scanner sc = new Scanner(System.in);
	        if(sc.hasNextInt()){
	            
	            int T = sc.nextInt();
	            
	            for(int i=0;i<T;i++){
	                
	                int N = sc.nextInt();
	                int X = sc.nextInt();
	                int max = 0;
	                for(int j=0;j<N;j++){
	                   
	                    int S = sc.nextInt();
	                    int R = sc.nextInt();
	                    
	                    if(S <= X && max <= R){
	                        max = R;
	                    }
	                }
	                System.out.println(max);
	            }
	        }
           sc.close();
	}
}
