import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
	static int[][] map, dp;
	static int n;
	static int[] dr= {-1,1,0,0};
	static int[] dc= {0,0,-1,1};
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n=Integer.parseInt(br.readLine());
		
		map=new int[n][n];
		
		StringTokenizer st;
		for(int i=0;i<n;i++) {
			st=new StringTokenizer(br.readLine());
			
			for(int j=0;j<n;j++) {
				map[i][j]=Integer.parseInt(st.nextToken());
			}
		}
		
		dp=new int[n][n]; // i,j에서 시작했을 때 최대 이동수 
		for(int i=0;i<n;i++) Arrays.fill(dp[i],-1);
		int answer=0;
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				answer=Math.max(answer,dp(i,j));
			}
		}
		
		System.out.println(answer);
	}

	private static int dp(int i, int j) {
		if(dp[i][j]!=-1) {
			return dp[i][j];
		}
		
		dp[i][j]=1;
		
		for(int d=0;d<4;d++) {
			int nextR=i+dr[d];
			int nextC=j+dc[d];
			
			if(nextR < 0 || nextR >= n || nextC < 0 || nextC >= n) {
				continue;
			}
			 
			if(map[nextR][nextC] > map[i][j]) {
				dp[i][j] = Math.max(dp[i][j], dp(nextR,nextC)+1);
			}
		}
		
		return dp[i][j];
	}
}

/*



 */

