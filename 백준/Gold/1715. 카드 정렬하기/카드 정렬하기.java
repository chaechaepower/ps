import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		
		for(int i=0;i<n;i++) {
			pq.offer(Integer.parseInt(br.readLine()));
		}
		
		int answer=0;
		
		while(true) {
			if(pq.size()==1) {
				break;
			}
			
			int a = pq.poll();
			int b = pq.poll();
			
			int result = a+b;
			answer+=result;
			pq.offer(result);
		}
		
		System.out.println(answer);
	}
}


/*
 
 

 */
