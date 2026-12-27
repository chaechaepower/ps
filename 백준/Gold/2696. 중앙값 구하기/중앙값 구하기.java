import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int testN=Integer.parseInt(br.readLine());
				
		while(testN-->0) {
			int m=Integer.parseInt(br.readLine()); // 수열의 크기 
			
			StringTokenizer st=new StringTokenizer(br.readLine());
			
			List<Integer> progress = new ArrayList<>();
			List<Integer> result = new ArrayList<>();

			//10넘어갈때마다, 홀수일때마다 
			for(int i=1;i<=m;i++) {
				int now = Integer.parseInt(st.nextToken());
				progress.add(now);
				
				if(i%2!=0) {
					Collections.sort(progress);
					result.add(progress.get(progress.size()/2));
				}
				
				if(i%10==0) {
					st=new StringTokenizer(br.readLine());
				}
			}
			
			System.out.println(result.size());
			for(int i=0;i<result.size();i++) {
				System.out.print(result.get(i)+" ");
				if((i+1)%10==0) {
					System.out.println();
				}
			}
			System.out.println();
		}
	}
}

/*

1 3 5 7 9

1~10000




 */

