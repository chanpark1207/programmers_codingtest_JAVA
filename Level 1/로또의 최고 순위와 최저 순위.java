// 문제 : 6개의 번호중에서 모르는 번호는 0으로 표시되어있다 정답 번호 6개랑 비교하여 최고 등수 최저 등수를 구하시오(로또와 같은 등수 채점)

// 나는 항상 예외적인 경우를 생각을 못하는것 같다. 이번에도 west와 best가 각각 0일때를 생각하지 못했다.
// 등수를 구하는과정에서 등수 배열을 하나 만들어서 맵핑 하였다. 

// 코드
class Solution {
    public int[] solution(int[] lottos, int[] win_nums) {
        int[] answer = new int[2];
        int[] rank = {6,5,4,3,2,1};
        int best = 0;
        int west = 0;
        for(int i = 0; i < 6; i++){
            for(int j = 0; j < 6; j++){
                if(lottos[i] == win_nums[j]){
                    best++;
                    west++;
                }
            }
            if(lottos[i] == 0){
                best++;
            }
        }
        if(west == 0){
            west = 1;
        }
        if(best == 0){
            best = 1;
        }
        answer[0] = rank[best-1];
        answer[1] = rank[west-1];
        
        
        return answer;
    }
}ddddddd
