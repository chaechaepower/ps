import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            Set<String> set = new HashSet<>();

            for (int i = 0; i < n; i++) {
                set.add(br.readLine());
            }

            boolean flag = true;

            for (String phone : set) {
                for (int i = 1; i < phone.length(); i++) {
                    if (set.contains(phone.substring(0, i))) {
                        flag = false;
                        break;
                    }
                }

                if (!flag) break;
            }

            sb.append(flag ? "YES" : "NO").append("\n");
        }

        System.out.print(sb);
    }
}