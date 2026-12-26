import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st=new StringTokenizer(br.readLine());
		
		int n=Integer.parseInt(st.nextToken()); // 가수 
		int m=Integer.parseInt(st.nextToken()); // 보조pd의 수
		
		int[] indegree= new int[n+1]; // 0은 x
		List<Integer>[] list = new ArrayList[n+1];
		for(int i=1;i<n+1;i++) list[i]=new ArrayList<>();
		
		while(m-->0) {
			st=new StringTokenizer(br.readLine());
			int cnt=Integer.parseInt(st.nextToken());
			int u=Integer.parseInt(st.nextToken());
			
			while(--cnt>0) {
				int v=Integer.parseInt(st.nextToken());
				list[u].add(v);
				indegree[v]++;
				u=v;
			}
		}
		
		Queue<Integer> queue= new LinkedList<>();
		for(int i=1;i<n+1;i++) {
			if(indegree[i]==0) queue.offer(i);
		}
		
		List<Integer> answer= new ArrayList<>();
		
		while(!queue.isEmpty()) {
			int now = queue.poll();
			answer.add(now);
			
			for(int e:list[now]) {
				if(--indegree[e]==0) {
					queue.offer(e);
				}
			}
		}
		
		if(answer.size()!=n) {
			System.out.println(0);
			return;
		}
		
		for(int e:answer) {
			System.out.println(e);
		}
	}
}

/*

1.진입차수가 0인 노드를 큐에 넣는다
2.큐에서 빼고 answer에 추가. 
3.연결된 노드 진입차수 --, 0일 경우 큐에 추가 


 */

