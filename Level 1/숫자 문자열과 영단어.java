// 문제 : 숫자와 문자가 섞인 문자열이 주어지는데 문자열을 해당 정수 바꾼후 정수로 출력하는 문제이다. 

// 어려웠던점 : replace라는 것을 몰랐어서 굉장히 헤맴 진짜 말도 안되게
// 처음음에는 중첩 for문으로 접근을 하려 했으나 문자열이 정수인지 문자인지 판단하는데 막힘

// 코드
class Solution {
    public int solution(String s) {
        int answer = 0;
        String as = s;
        String[] password = {"zero", "one", "two", "three", "four", 
                            "five", "six", "seven", "eight", "nine"};
        for(int i = 0; i < password.length; i++){
            as = as.replace(password[i], String.valueOf(i));
        }
        answer = Integer.parseInt(as);
        return answer;
    }
}
