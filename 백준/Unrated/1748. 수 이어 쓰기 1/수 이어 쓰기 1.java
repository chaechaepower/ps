import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		
		int total=0;
		int cnt=1;
		int ten=10;
		
		for(int i=1;i<=n;i++) {
			if(i==ten) {
				cnt++;
				ten *= 10;
			}
			
			total+=cnt;
		}
		
		System.out.println(total);
	}
}

/*
 * 10 넘어갈 때마다 자릿수++
 * 
 * 10 100 1000 
 */

