import java.util.*;
import java.math.*;
import java.io.*;

class Solution {
  	public int[] solution(String[] genres, int[] plays) {
        Map<String,List<Integer>> map1 = new HashMap<>(); // 장르별 노래
        Map<String,Integer> map2 = new HashMap<>(); // 장르별 총 재생횟수
        
        for(int i=0;i<genres.length;i++){
            if(!map1.containsKey(genres[i])){
                map1.put(genres[i], new ArrayList<>());
            }
            map1.get(genres[i]).add(i);

            map2.put(genres[i], map2.getOrDefault(genres[i],0)+plays[i]);
        }
        
        // 1. 장르별 총 재생횟수 비교
        List<String> sortedGenres = new ArrayList<>(map2.keySet());
        Collections.sort(sortedGenres, (s1,s2)-> map2.get(s2)-map2.get(s1));
        
        // 2. 장르별 노래 재생횟수 비교
        List<Integer> result = new ArrayList<>();
        
        for(String genre:sortedGenres){
            // 한 개면 하나만 
            List<Integer> idxs = map1.get(genre);
            
            if(idxs.size()==1){
                result.add(idxs.get(0));
                continue;
            }
            
            Collections.sort(idxs, (i1,i2)-> plays[i2]-plays[i1]);
            
            result.add(idxs.get(0));
            result.add(idxs.get(1));
        }
        
        int[] answer = new int[result.size()];
        for(int i=0;i<answer.length;i++){
            answer[i]=result.get(i);
        }
        
        return answer;
    }
}


/*

1. 장르별 총 재생횟수 비교
2. 장르별 노래 재생횟수 비교



*/