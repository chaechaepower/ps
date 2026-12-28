import java.util.*;
import java.io.*;
import java.math.*;

public class Main {
		
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		StringBuilder sb = new StringBuilder();
		
		while(n-->0) {
			String line = br.readLine();
			sb.append(line.substring(0,1).toUpperCase());
			sb.append(line.substring(1,line.length()));
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}


