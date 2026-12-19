import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
	static int n;
	static int[][] map;
	static boolean[][] visited;
	static int[] dr= {-1,1,0,0};
	static int[] dc= {0,0,-1,1};

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n = Integer.parseInt(br.readLine());
		
		map = new int[n][n];
		StringTokenizer st;
		
		for(int i=0;i<n;i++) {
			st=new StringTokenizer(br.readLine());
			
			for(int j=0;j<n;j++) {
				map[i][j]=Integer.parseInt(st.nextToken());
			}
		}
		
		// 1. 각 섬 구분
		visited=new boolean[n][n];
		int cnt=1;
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(!visited[i][j] && map[i][j]!=0) {
					dfs(i,j,cnt);
					cnt++;
				}
			}
		}
		
		// 2. 각 섬에서 다른 섬으로 가는 최소 길이의 다리 구하고 그 중 최솟값 
		int min=Integer.MAX_VALUE;
		
		for(int c=1;c<=cnt;c++) { // 각 섬에 대해 
			Queue<int[]> queue=new LinkedList<>();
			visited=new boolean[n][n];
			
			for(int i=0;i<n;i++) {
				for(int j=0;j<n;j++) {
					if(map[i][j]==c) {
						queue.offer(new int[] {i,j,0});
						visited[i][j]=true;
					}
				}
			}
			
			while(!queue.isEmpty()) {
				int[] now = queue.poll();
				int nowR=now[0];
				int nowC=now[1];
				int nowD=now[2];
				
				if(map[nowR][nowC]!=0 && map[nowR][nowC]!=c) {
					min = Math.min(min, nowD-1);
					break;
				}
				
				for(int d=0;d<4;d++) {
					int nextR=nowR+dr[d];
					int nextC=nowC+dc[d];
					
					if(nextR<0 || nextR>=n || nextC<0 || nextC>=n) {
						continue;
					}
					
					if(visited[nextR][nextC] || map[nextR][nextC]==c) {
						continue;
					}
					
					queue.offer(new int[] {nextR,nextC,nowD+1});
					visited[nextR][nextC]=true;
				}
			}
		}
		
		System.out.println(min);
	}

	private static void dfs(int i, int j, int cnt) {
		visited[i][j]=true;
		map[i][j]=cnt;
		
		for(int d=0;d<4;d++) {
			int nextR=i+dr[d];
			int nextC=j+dc[d];
			
			if(nextR<0 || nextR>=n || nextC<0 || nextC>=n) {
				continue;
			}
			
			if(visited[nextR][nextC]) {
				continue;
			}
			
			if(map[nextR][nextC]==0) {
				continue;
			}
			
			dfs(nextR,nextC,cnt);
		}
	}
}

/*
 * 1. 각 섬 구분
 * 2. 각 섬에서 다른 섬으로 가는 최소 길이의 다리 구하고 그 중 최솟값 
 * 각 섬 위치를 큐에 다 넣고 다른 섬에 도착하는 최소 거리 
 * 
 */

