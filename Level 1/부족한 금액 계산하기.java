// 문제 : 가격, 가능금액, 횟수 가 변수로 주어지는데 가격은 한번탈때마다 2배 3배 4배 계속 증가한다. 횟수를 다 이용한 후 부족한 금액을 구하고 부족하지 않다면 0을 출력하라

// sum을 long타입으로 계산하지 않아서 오류가 있었는데 초반에 찾지 못했다.

// 코드
class Solution {
    public long solution(int price, int money, int count) {
        long answer = -1;
        long sum = 0;
        for(int i = 1; i <= count; i++){
            sum += price*i;
        }
        if(sum > money){
            answer = sum-money;
        }else{
            answer = 0;
        }
        return answer;
    }
}
