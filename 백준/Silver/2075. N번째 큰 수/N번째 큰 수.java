import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine());
		
		int[][] board = new int[n][n];
		
		StringTokenizer st;
		
		for(int i=0;i<n;i++) {
			st=new StringTokenizer(br.readLine());
			
			for(int j=0;j<n;j++) {
				board[i][j]=Integer.parseInt(st.nextToken());
			}
		}
		
		PriorityQueue<int[]> pq=new PriorityQueue<>((e1,e2)->e2[2]-e1[2]);
		
		for(int i=0;i<n;i++) {
			pq.offer(new int[] {n-1,i,board[n-1][i]});
		}
		
		for(int i=0;i<n-1;i++) {
			int[] now = pq.poll();
			int r=now[0]-1;
			int c=now[1];
			
			if(r>=0) {
				pq.offer(new int[] {r,c,board[r][c]});
			}
		}
		
		
		System.out.println(pq.peek()[2]);
	}
}

/*

1. 우선순위 큐에 마지막 행 다 넣(행,열,숫자 넣기)
2. 큰 순서대로 1개씩 빼면서 바로 윗 행 숫자 넣기  

 */

