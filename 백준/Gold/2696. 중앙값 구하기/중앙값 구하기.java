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
			
			PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
			PriorityQueue<Integer> minHeap = new PriorityQueue<>();
			List<Integer> result = new ArrayList<>();
			
			//10넘어갈때마다, 홀수일때마다 
			for(int i=1;i<=m;i++) {
				int now = Integer.parseInt(st.nextToken());
				
				// 1. heap 간 균형
				if(maxHeap.size()==minHeap.size()) {
					maxHeap.offer(now);
				}else {
					minHeap.offer(now);
				}
				
				// 2. max, min 비교
				if(!minHeap.isEmpty() && maxHeap.peek() > minHeap.peek()) {
					int max=maxHeap.poll();
					int min=minHeap.poll();
					
					maxHeap.offer(min);
					minHeap.offer(max);
				}
				
				if(i%2!=0) {
					result.add(maxHeap.peek());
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

작은 수들을 최대힙에 저장
큰 수를 최소힙에 저장 



 */

