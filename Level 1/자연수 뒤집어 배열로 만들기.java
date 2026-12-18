// 문제 : 자연수 n을 뒤집어 각 자리 숫자를 원소로 가지는 배열 형태로 리턴해주세요. 예를들어 n이 12345이면 [5,4,3,2,1]을 리턴

// 자리수를 나누기 10을 하며 구할까 문자형으로 변경후 자리수를 구할까 고민하였는데 형변환이 더 풀이가 간단할것 같아 선택하였다.

// 코드

class Solution {
    public int[] solution(long n) {
        String strn = String.valueOf(n);
        int[] answer = new int[strn.length()];
        int count = 0;
        
        for(int i = strn.length(); i > 0; i--){
            answer[count] = Integer.parseInt(strn.substring(i-1,i));
            count++;
        }
       

        return answer;
    }
}
