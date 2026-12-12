import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int testN = Integer.parseInt(br.readLine());

		for (int t = 1; t <= testN; t++) {
			Queue<int[]> queue = new LinkedList<>();

			int convN = Integer.parseInt(br.readLine());

			StringTokenizer st = new StringTokenizer(br.readLine());

			int homeX = Integer.parseInt(st.nextToken());
			int homeY = Integer.parseInt(st.nextToken());
			queue.offer(new int[] { homeX, homeY });

			int[][] points = new int[convN + 1][2];

			for (int i = 0; i < convN; i++) {
				st = new StringTokenizer(br.readLine());
				int convX = Integer.parseInt(st.nextToken());
				int convY = Integer.parseInt(st.nextToken());

				points[i][0] = convX;
				points[i][1] = convY;
			}

			st = new StringTokenizer(br.readLine());
			int festX = Integer.parseInt(st.nextToken());
			int festY = Integer.parseInt(st.nextToken());
			points[convN][0] = festX;
			points[convN][1] = festY;

			boolean[] visited = new boolean[convN + 1];
			boolean success = false;

			while (!queue.isEmpty() && !success) {
				int[] now = queue.poll();
				int nowX = now[0];
				int nowY = now[1];

				for (int i = 0; i < convN + 1; i++) {
					if (visited[i])
						continue;

					int nextX = points[i][0];
					int nextY = points[i][1];
					
					if(Math.abs(nowX-nextX)+Math.abs(nowY-nextY)<=1000){
						if(i==convN) {
							success=true;
							break;
						}
						
						queue.offer(new int[] {nextX,nextY});
						visited[i]=true;
					}
				}
			}
			
			System.out.println(success ? "happy" : "sad");
		}

	}
}

/*
 * 1000m까지 걸어갈 수 있음
 * 
 * 현재 위치에서 1000m안에 있는 지점 찾아서 큐에 넣기 목적지 찾으면 happy, 못찾으면 sad
 * 
 * 
 */