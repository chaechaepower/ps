import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
	static int[] basicDr= {-1,1,0,0};
	static int[] basicDc= {0,0,-1,1};
	static int[] horseDr= {-1,-2,-2,-1,1,2,2,1};
	static int[] horseDc= {-2,-1,1,2,-2,-1,1,2};
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int k=Integer.parseInt(br.readLine());
		
		StringTokenizer st=new StringTokenizer(br.readLine());
		
		int w=Integer.parseInt(st.nextToken());
		int h=Integer.parseInt(st.nextToken());
		
		int[][] map =  new int[h][w];
		
		for(int i=0;i<h;i++) {
			st=new StringTokenizer(br.readLine());
			
			for(int j=0;j<w;j++) {
				map[i][j]=Integer.parseInt(st.nextToken());
			}
		}
		
		boolean[][][] visited=new boolean[h][w][k+1];
		Queue<int[]> queue = new LinkedList<>();
		queue.offer(new int[] {0,0,0,k}); //r,c,동작수,남은 말 움직임 
		visited[0][0][0]=true;
		int answer=-1;
		
		while(!queue.isEmpty()) {
			int[] now = queue.poll();
			int nowR=now[0];
			int nowC=now[1];
			int nowDis=now[2];
			int rest=now[3];
			
			if(nowR==h-1 && nowC==w-1) {
				answer=nowDis;
				break;
			}
			
			for(int d=0;d<4;d++) {
				int nextR=now[0]+basicDr[d];
				int nextC=now[1]+basicDc[d];
				
				if(nextR<0 || nextR>=h || nextC<0 || nextC>=w) {
					continue;
				}
				
				if(map[nextR][nextC]==1) {
					continue;
				}
				
				if(visited[nextR][nextC][rest]) {
					continue;
				}
				
				queue.offer(new int[] {nextR,nextC,nowDis+1,rest});
				visited[nextR][nextC][rest]=true;
			}
			
			if(rest<=0) continue;
			
			for(int d=0;d<8;d++) {
				int nextR=now[0]+horseDr[d];
				int nextC=now[1]+horseDc[d];
				
				if(nextR<0 || nextR>=h || nextC<0 || nextC>=w) {
					continue;
				}
				
				if(map[nextR][nextC]==1) {
					continue;
				}
				
				if(visited[nextR][nextC][rest-1]) {
					continue;
				}
				
				queue.offer(new int[] {nextR,nextC,nowDis+1,rest-1});
				visited[nextR][nextC][rest-1]=true;
			}
		}
		
		System.out.println(answer);
	}
}

/*
 
 기존 4방향 + 8방향
 8방향은 k가 0이 되기 전까지 사용 가능(사용횟수 관리) 
 
 주의: 장애물, 격자 밖, 방문한 곳  
 
 */

