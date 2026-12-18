// 문제 : 정수 배열 arr에서 divisor로 나눠떨어지는 값을 오름차순으로 정렬하시오(배열로)

// 코드
import java.util.*;

class Solution {
    public int[] solution(int[] arr, int divisor) {
        ArrayList<Integer> al = new ArrayList<>();
        boolean check = true;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % divisor == 0){
                al.add(arr[i]);
                check = false;
            }
        }
        if(check){
            al.add(-1);
        }
        int[] answer = new int[al.size()];
        for(int i = 0; i < answer.length; i++){
            answer[i] = al.get(i);
        }
        Arrays.sort(answer);
        return answer;
    }
}
