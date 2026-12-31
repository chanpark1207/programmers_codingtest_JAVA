// 문제 : 전체 스테이지 수 N과 플레이어가 멈춰 있는 스테이지 배열 stages가 주어질 때, 
// 각 스테이지의 실패율 (도달했으나 클리어 못한 인원) / (도달한 인원)을 계산해 내림차순으로 정렬한 스테이지 번호 배열을 반환하는 문제입니다.
// 도달유저가 없다면 0으로 처리

// 굉장히 굉장히 어려웠다.
// 긴시간 끝네 풀었는데 계속 70점이 나왔지만 해답을 찾지 못했다.
// 이유는 분모가 0일때를 따로 처리하지 않아서 생기는 거였다. 

// 코드
import java.util.*;

class Solution {
    public int[] solution(int N, int[] stages) {
        HashMap<Integer, Double> hm = new HashMap<>();
        Double[] rank = new Double[N];
        int[] answer = new int[N];
        Double bunmo = 0.0;
        Double bunja = 0.0;
        for(int i = 0; i < N; i++){
            for(int j = 0; j < stages.length; j++){
                if(i+1 <= stages[j]){
                    bunmo++;
                }
                if(i+1 == stages[j]){
                    bunja++;
                }
            }
            if(bunmo == 0.0){
                hm.put(i+1, 0.0);
                rank[i] = 0.0;
            }else{
                hm.put(i+1, bunja / bunmo);
                rank[i] = bunja / bunmo;
            }
            
            bunja = 0.0;
            bunmo = 0.0;
        }
        Arrays.sort(rank);
        for(int i = 0, j = rank.length-1; i < j; i++, j--){
            Double yyy = rank[i];
            rank[i] = rank[j];
            rank[j] = yyy;
        }
        for(int i = 0; i < N; i++){
            int j = 1;
            boolean check = true;
            while(check){
                if(rank[i].equals(hm.get(j))){
                    hm.remove(j);
                    answer[i] = j;
                    check = false;
                }
                j++;
            }
        }
        
        return answer;
    }
}
