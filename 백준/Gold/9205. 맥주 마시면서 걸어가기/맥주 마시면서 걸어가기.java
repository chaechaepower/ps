import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int testN = Integer.parseInt(br.readLine());
		
		for(int t=1;t<=testN;t++) {
			int n = Integer.parseInt(br.readLine()); // 편의점 개수 
			StringTokenizer st= new StringTokenizer(br.readLine());
			
			int homeX=Integer.parseInt(st.nextToken());
			int homeY=Integer.parseInt(st.nextToken());
			
			Queue<int[]> queue = new LinkedList<>();
			queue.offer(new int[] {homeX,homeY});
			
			List<int[]> list = new ArrayList<>();
			
			for(int i=0;i<n;i++){
				st= new StringTokenizer(br.readLine());
				int convX=Integer.parseInt(st.nextToken());
				int convY=Integer.parseInt(st.nextToken());
				list.add(new int[] {convX,convY});
			}
			
			st= new StringTokenizer(br.readLine());
			int festvX=Integer.parseInt(st.nextToken());
			int festvY=Integer.parseInt(st.nextToken());
			list.add(new int[] {festvX,festvY});
			
			boolean success=false;
			
			while(!queue.isEmpty()) {
				int[] now = queue.poll();
				int nowX=now[0];
				int nowY=now[1];
				
				if(nowX==festvX && nowY==festvY) {
					success=true;
					break;
				}
				
				for(int i=0;i<list.size();i++) {
					int[] next=list.get(i);
					int nextX=next[0];
					int nextY=next[1];
					
					if(Math.abs(nextX-nowX)+Math.abs(nextY-nowY) <= 1000) {
						queue.offer(new int[] {nextX,nextY});
						list.remove(i);
					}
				}
			}
			
			System.out.println(success?"happy":"sad");
		}
	
	}
}

/*
 *
 * 1000m 안에 편의점/페스티벌 있어야함
 * bfs. 현재 위치에서 1000m 내 갈 수 있는 편/페 확인 
 * 
 */

