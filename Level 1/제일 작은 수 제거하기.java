// 문제 : 정수가 담긴 배열에서 가장 작은수을 제거하고 출력한다. 값이 하나일경우 -1을 출력

// 코드
class Solution {
    public int[] solution(int[] arr) {
        if(arr.length-1 == 0){
            int[] no = new int[1];
            no[0] = -1;
            return no;
        }
        int[] answer = new int[arr.length-1];
        int min = arr[0];
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }
        
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != min){
                answer[count] = arr[i];
                count++;
            }
        }
        return answer;
    }
}
