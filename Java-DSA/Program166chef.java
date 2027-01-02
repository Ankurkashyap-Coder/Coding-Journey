import java.util.*;

class Program166chef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int T = sc.nextInt();
            for (int i = 0; i < T; i++) {
                int N = sc.nextInt();
                int S = sc.nextInt();
                int max = 0;
                
                for (int j = 0; j <= N; j++) {
                    int secondDish = S - j;
                    // Check if secondDish is within the valid range [0, N]
                    if (secondDish >= 0 && secondDish <= N) {
                        int diff = Math.abs(j - secondDish);
                        if (diff > max) {
                            max = diff;
                        }
                    }
                }
                System.out.println(max);
            }
        }
        sc.close();
    }
}
