// 문제 : 공백으로 나누어진 여러단어가 들어간 문자열 s가 주어질때 단어의 홀수는 소문자로 짝수는 대문자로 바꿔서 출력

// 소문자 변환 .toLowerCase()
// 대문자 변환 .toUpperCase()

// 자꾸 문제를 이해를 못해서 일을 두번함.. 이번에는 단어마다 인지 모르고 그냥 했었음

// 코드
class Solution {
    public String solution(String s) {
        String answer = "";
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.substring(i,i+1).equals(" ")){
                answer += " ";
                count = 0;
            }else{
                if(count%2 == 1){
                    answer += s.substring(i,i+1).toLowerCase();
                    count++;
                }else{
                    answer += s.substring(i,i+1).toUpperCase();
                    count++;
                }   
            }
        }
        return answer;
    }
}
