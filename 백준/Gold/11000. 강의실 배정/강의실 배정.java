import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		
		StringTokenizer st;
		
		int[][] lesson = new int[n][2];
		
		for(int i=0;i<n;i++) {
			st = new StringTokenizer(br.readLine());
			lesson[i][0]= Integer.parseInt(st.nextToken());
			lesson[i][1]= Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(lesson,(e1,e2)->e1[0]-e2[0]);
		
		PriorityQueue<Integer> pq =new PriorityQueue<>();
		pq.offer(lesson[0][1]);
		
		for(int i=1;i<n;i++) {
			int nowS=lesson[i][0];
			int nowT=lesson[i][1];
			
			if(nowS>=pq.peek()) {
				pq.poll();	
			}
			
			pq.offer(nowT);
		}
		
		System.out.println(pq.size());
	}
}


/*
 
 1. 시작순으로 확인
 2. 큐에서 가장 빨리 끝나는 종료시간과 비교 
재사용 가능 -> 기존 값 pq에서 뺴고 현재 값으로 
재사용 불가 -> pq에 추가 


마지막에 남는 pq.size()가 최소 강의실 수 
 */


