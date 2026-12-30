// 문제 : 1부터 입력받은 숫자 n 사이에 있는 소수의 개수를 반환하는 함수을 만드시오. (소수는 약수를 1과 자기자신만 가지는 수)

// 레벨1인지 의심이 들정도로 굉장히 어려웠다.
// 이 접근법이 맞는지는 모르지만 소수가 아닌 수들이 n의 절반의 수들의 배수들을 제외한 숫자라는 것을파악하고 적용하였다.
// 소수가 될수 없는 0과 1은 먼저 true로 바꿔둔뒤 진행하였다.
// while문 조건을 정하는부분에서 고민을 많이 하였다. 
// 처음에는 rhq+i로 했었는데 계속 해서 index가 초과된곳에 접근한다는 오류가 있었다.
// rhq의 값이 들어가기전에 검사할수 있도록 i*count로 하였다. (쓸데없는 변수 생성으로 인한 폐해라고 생각한다. 지금보니 없어도 될것 같다.)

// 코드
class Solution {
    public int solution(int n) {
        int answer = 0;
        int counts = 0;
        int rhq = 0;
        boolean[] check = new boolean[n+1];
        check[0] = true;
        check[1] = true;
        for(int i = 2; i*i <= n; i++){
            counts = 2;
            rhq = 0;
            while(i*counts <= n){
                rhq = i*counts;
                check[rhq] = true;
                counts++;
            }
        }
        for(int i = 0; i < check.length; i++){
            if(!check[i]){
                answer++;
            }
        }
        return answer;
    }
}
