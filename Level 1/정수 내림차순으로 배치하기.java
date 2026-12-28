// 문제 : 정수n의 각 자릿수를 내림차순으로 정렬하고 정수로 다시 출력

// Integer.parseInt에서 i가 대문자인걸 계속 헷갈림
// 내림차순 정렬에서 Arrays.sort(배열,Collections.reverseOrder())은 Integer형 배열만 적용이 된다는 사실(int형 내림차순은 없는것 같음)

// 코드
import java.util.*;

class Solution {
    public long solution(long n) {
        long answer = n;
        int pvalue = 1;
        
        while(answer >= 10){
            answer /= 10;
            pvalue++;
        }
        answer = 0;
        Integer[] ll = new Integer[pvalue];
        String nn = Long.toString(n);
        for(int i = 0; i < pvalue; i++){
            ll[i] = Integer.parseInt(nn.substring(i,i+1));
        }
        Arrays.sort(ll,Collections.reverseOrder());
        long rhq = 1;
        int count = 0;
        for(Integer i : ll){
            rhq = 1;
            for(int j = count; j < pvalue-1; j++){
                rhq *= 10;
            }
            answer += i * rhq;
            count++;
        }
        return answer;
    }
}
