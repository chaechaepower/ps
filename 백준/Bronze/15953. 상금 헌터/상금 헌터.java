import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int t = Integer.parseInt(br.readLine());
		
		while(t-->0) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
						
			System.out.println(getFirstPrize(a)+getSecondPrize(b));
		}
	}
	
	private static int getFirstPrize(int grade) {
	    if (grade == 0) return 0;
	    if (grade == 1) return 5000000;
	    if (grade <= 3) return 3000000;
	    if (grade <= 6) return 2000000;
	    if (grade <= 10) return 500000;
	    if (grade <= 15) return 300000;
	    if (grade <= 21) return 100000;

	    return 0;
	}
	
	private static int getSecondPrize(int grade) {
	    if (grade == 0) return 0;
	    if (grade == 1) return 5120000;
	    if (grade <= 3) return 2560000;
	    if (grade <= 7) return 1280000;
	    if (grade <= 15) return 640000;
	    if (grade <= 31) return 320000;

	    return 0;
	}
}


/*

1     3    6   10
500  300  200  50 


 */
