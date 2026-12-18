// 문제 : 대문자와 소문자가 섞여있는 문자열 s가 주어집니다. s에 'p'의 개수와 'y'의 개수를 비교해 같으면 True, 다르면 False를 return 하는 solution를 완성


// 코드
class Solution {
    boolean solution(String s) {
        boolean answer = true;
        int countP = 0;
        int countY = 0;
        for(int i = 0; i < s.length(); i++){
            if(s.substring(i,i+1).equals("p") || s.substring(i,i+1).equals("P")){
                countP++;
            }else if(s.substring(i,i+1).equals("y") || s.substring(i,i+1).equals("Y")){
                countY++;
            }
        }
        if(countP != countY){
            answer = false;
        }
        return answer;
    }
}
