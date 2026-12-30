import java.util.*;
import java.io.*;
import java.math.*;

public class Main {


	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int testN = Integer.parseInt(br.readLine()); 
		
		while(testN-->0) {
			int k = Integer.parseInt(br.readLine()); 
			
			TreeMap<Integer,Integer> map=new TreeMap<>();
			
			while(k-->0) {
				st = new StringTokenizer(br.readLine());
				String command=st.nextToken();
				int num=Integer.parseInt(st.nextToken());
				
				switch(command) {
				case "I":					
					map.put(num,map.getOrDefault(num,0)+1);
					break;
					
				case "D":
					
					if(map.isEmpty()) continue;
					
					int remove;
					
					if(num==1) {
						remove=map.lastKey();
					}else {
						remove=map.firstKey();
					}
					
					if(map.get(remove)==1) {
						map.remove(remove);
					}else {
						map.put(remove,map.get(remove)-1);
					}
					
					break;
				}
			}
			
			System.out.println(map.isEmpty() ? "EMPTY" : map.lastKey()+" "+ map.firstKey());
		}
	}
}

/*


 

 */
