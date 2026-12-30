// 문제 : 각부서 별로 물품비를 담은 배열이 정해질때 전체 예산budget에서 최대 몇개의 부서를 지원해줄수 있는지 구하기

// 가장작은값부터 지원해줘야 최대 개수를 구할수 있다고 판단하였다.
// 정렬을 이용하여 정렬한 후 예산과 비교하며 구하였다.

// 다른사람의 풀이중 예산에서 부서별 비용을 빼가면서 계산하는것 방법도 효율적으로 보였다. 

// 코드
import java.util.*;

class Solution {
    public int solution(int[] d, int budget) {
        int answer = 0;
        int sum = 0;
        Arrays.sort(d);
        for(int i = 0; i < d.length; i++){
            sum += d[i];
            if(sum <= budget){
                answer++;
            }else{
                break;
            }
        }
        return answer;
    }
}
