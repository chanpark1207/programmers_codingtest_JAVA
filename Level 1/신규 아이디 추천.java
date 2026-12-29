// 문제 : 아이디가 주어질때 주어진 조건에 맞게 최종 아이디를 추천
// 1단계 new_id의 모든 대문자를 대응되는 소문자로 치환합니다.
// 2단계 new_id에서 알파벳 소문자, 숫자, 빼기(-), 밑줄(_), 마침표(.)를 제외한 모든 문자를 제거합니다.
// 3단계 new_id에서 마침표(.)가 2번 이상 연속된 부분을 하나의 마침표(.)로 치환합니다.
// 4단계 new_id에서 마침표(.)가 처음이나 끝에 위치한다면 제거합니다.
// 5단계 new_id가 빈 문자열이라면, new_id에 "a"를 대입합니다.
// 6단계 new_id의 길이가 16자 이상이면, new_id의 첫 15개의 문자를 제외한 나머지 문자들을 모두 제거합니다.
//      만약 제거 후 마침표(.)가 new_id의 끝에 위치한다면 끝에 위치한 마침표(.) 문자를 제거합니다.
// 7단계 new_id의 길이가 2자 이하라면, new_id의 마지막 문자를 new_id의 길이가 3이 될 때까지 반복해서 끝에 붙입니다.
 
// 효율보다 너무 직관적으로만 푼것 같아서 아쉬움이 남음 replaceAll이란걸 처음알게됨
// replace는 다음에 다시 집고 넘어가야 할것 같음

// 코드
class Solution {
    public String solution(String new_id) {
        String answer = new_id;
        // 1단계
        answer = answer.toLowerCase();
        // 2단계
        answer = answer.replaceAll("[^0-9a-z-_.]","");
        // 3단계
        answer = answer.replaceAll("\\.+",".");
        // 4단계
        answer = answer.replaceAll("^\\.+|\\.$","");
        // 5단계
        if(answer.isEmpty()){
            answer = "a";
        }
        // 6단계
        if(answer.length() >= 16){
            answer = answer.substring(0,15);
            answer = answer.replaceAll("^\\.+|\\.$","");
        }
        // 7단계
        if(answer.length() <= 2){
            while(answer.length() != 3){
                answer += answer.substring(answer.length()-1,answer.length());
            }
        }
        return answer;
    }
}
