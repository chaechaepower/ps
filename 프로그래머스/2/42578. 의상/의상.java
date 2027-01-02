import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        Map<String,List<String>> map = new HashMap<>();
        
        for(int i=0;i<clothes.length;i++){
            String name = clothes[i][0];
            String type = clothes[i][1];
            
            if(!map.containsKey(type)){
                map.put(type, new ArrayList<>());
            }
            
            map.get(type).add(name);
        }
        
        int result=1;
        
        for(String type: map.keySet()){
               result *= map.get(type).size()+1;
        }
        
        return result-1;
	}
}

/*
headgear
ㄴ yellow_hat, green_turban

eyewear
ㄴ blue_sunglasses




*/