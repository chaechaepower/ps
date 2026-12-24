import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
	static char[][] map;
	static int n,m;
	static int[] dr= {-1,1,0,0};
	static int[] dc= {0,0,-1,1};
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());
		
		n=Integer.parseInt(st.nextToken());
		m=Integer.parseInt(st.nextToken());
		
		Queue<int[]> queue=new LinkedList<>();
		boolean[][] visited=new boolean[n][m];
		
		map=new char[n][m];
		
		for(int i=0;i<n;i++) {
			String line = br.readLine();
			
			for(int j=0;j<m;j++) {
				map[i][j]=line.charAt(j);
				
				if(map[i][j]=='I') {
					queue.offer(new int[] {i,j});
					visited[i][j]=true;
				}
			}
		}
		
		int answer=0;
		
		while(!queue.isEmpty()) {
			int[] now = queue.poll();
			int nowR=now[0];
			int nowC=now[1];
						
			for(int d=0;d<4;d++) {
				int nextR=nowR+dr[d];
				int nextC=nowC+dc[d];
				
		        if(nextR < 0 || nextR >= n || nextC < 0 || nextC >= m) {
		        	continue;
		        }
		        
		        if(map[nextR][nextC]=='X' || visited[nextR][nextC]) {
		        	continue;
		        }
		        
		        if(map[nextR][nextC]=='P') {
		        	answer++;
		        }
		        
		        queue.offer(new int[] {nextR,nextC});
				visited[nextR][nextC]=true;
			}
		}
		
		
		System.out.println(answer!=0 ? answer : "TT");
	}
}

/*



 */

