import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
	static List<Integer>[] list ;
	static boolean[] visited;
	static int[] arr;
	static int seq;
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());
		
		int n=Integer.parseInt(st.nextToken());
		int m=Integer.parseInt(st.nextToken());
		int r=Integer.parseInt(st.nextToken());
		
		list = new ArrayList[n+1];
		for(int i=1;i<n+1;i++) list[i]=new ArrayList<>();
		
		for(int i=0;i<m;i++) {
			st=new StringTokenizer(br.readLine());
			int u=Integer.parseInt(st.nextToken());
			int v=Integer.parseInt(st.nextToken());
			
			list[u].add(v);
			list[v].add(u);
		}
		
		for(int i=1;i<n+1;i++) {
			Collections.sort(list[i]);
		}
	
		arr=new int[n+1];
		visited=new boolean[n+1];
		seq=1;
		dfs(r);
		
		for(int i=1;i<n+1;i++) {
			System.out.println(arr[i]);
		}
	}

	private static void dfs(int v) {
		visited[v]=true;
		arr[v]=seq++;
		
		for(int e:list[v]) {
			if(!visited[e]) {
				dfs(e);
			}
		}
	}
}

/*
 *

 * 
 */

