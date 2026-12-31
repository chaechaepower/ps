import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine()); 
		
		int[] oil=new int[n];
		int[] distance=new int[n-1];
		
		StringTokenizer st;
		
		st=new StringTokenizer(br.readLine());
		for(int i=0;i<n-1;i++) {
			distance[i]=Integer.parseInt(st.nextToken());
		}
		
		st=new StringTokenizer(br.readLine());
		for(int i=0;i<n;i++) {
			oil[i]=Integer.parseInt(st.nextToken());
		}
		
		long result=0;
		int idx=0;
		
		while(idx<n-1) {
			int limit=idx+1;
			while(limit<n-1 && oil[idx]<=oil[limit]) limit++;			
			
			long totalDistance=0;
			for(int i=idx;i<limit;i++) {
				totalDistance+=distance[i];
			}
			
			result+=totalDistance*oil[idx];
			idx=limit>idx?limit:idx+1;
		}
		
		System.out.println(result);
	}
}

/*

기름값이 더 작은 주유소가 있기 전까지 충전 
 
 
 

 */
