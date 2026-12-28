import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());
		
		int n = Integer.parseInt(st.nextToken()); // 보석 개수 
		int k = Integer.parseInt(st.nextToken()); // 가방 개수 
		
		int[][] jewels=new int[n][2];
		
		for(int i=0;i<n;i++) {
			st=new StringTokenizer(br.readLine()); 
			int m = Integer.parseInt(st.nextToken()); //무게 
			int v = Integer.parseInt(st.nextToken()); //가격 
			
			jewels[i][0]=m;
			jewels[i][1]=v;
		}
		
		int[] bags=new int[k];
		
		for(int i=0;i<k;i++) {
			bags[i]=Integer.parseInt(br.readLine());
		}
		
		long result=0;
		
		Arrays.sort(bags); // 무게 작은 순 
		Arrays.sort(jewels,(e1,e2)->Integer.compare(e1[0],e2[0])); // 무게 작은 순 
		
		PriorityQueue<Integer> pq=new PriorityQueue<>((e1,e2)->jewels[e2][1]-jewels[e1][1]); // 비싼 순 
		int idx=0;

		for(int i=0;i<k;i++) {
			int now = bags[i];
			
			while(idx<n && jewels[idx][0] <= now) {
				pq.offer(idx);
		        idx++;
			}
			
			if(!pq.isEmpty()) {
				int maxIdx=pq.poll();
				result+=jewels[maxIdx][1];
			}
		}
		
		System.out.println(result);
	}
}


/*

1. 작은 가방부터 확인
2. 해당 가방에 들어갈 수 있는 보석 중 가장 비싼 보석 



 */

