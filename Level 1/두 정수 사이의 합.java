// 문제 : 두 정수 a, b가 주어졌을 때 a와 b 사이에 속한 모든 정수의 합을 리턴하는 함수 구하기(a, b는 뭐 가 더 클지 모름 같을수도 있음)

// 코드
class Solution {
    public long solution(int a, int b) {
        long answer = 0;
        if(a == b){
            answer = a;
        }else if(a > b){
            for(int i = b; i <= a; i++){
                answer += i;
            }
        }else{
            for(int i = a; i <= b; i++){
                answer += i;
            }
        }
        return answer;
    }
}
