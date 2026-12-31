// 문제 : 왼손은 *, 오른손은 #에서 시작해 입력 번호 배열과 주손(left/right)에 따라 각 숫자를 누를 손가락 순서를 문자열로 구하는 문제다. 
// 1, 4, 7은 왼손(L), 3, 6, 9는 오른손(R)으로 누르고, 2, 5, 8, 0은 상하좌우 이동 거리 기준 더 가까운 손을 쓰며 거리가 같으면 주손을 따른다.

// 음.. 우선 일단 해보자라는 마인드로 했는데 되어버렸다.
// 정말 비효율적이긴 하지만 구조를 확실히 파악할수 있었다.
// 2차원배열로 각 숫자의 좌표를 미리 적어두는 방법이 더 효과적일것 같다.

// 코드
class Solution {
    public String solution(int[] numbers, String hand) {
        String answer = "";
        int[] left = {3,0};
        int[] right = {3,2};
        int Lsum = 0;
        int Rsum = 0;
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] == 1 || numbers[i] == 4 || numbers[i] == 7){
                answer += "L";
                if(numbers[i] == 1){
                    left[0] = 0;
                    left[1] = 0;
                }else if(numbers[i] == 4){
                    left[0] = 1;
                    left[1] = 0;
                }else if(numbers[i] == 7){
                    left[0] = 2;
                    left[1] = 0;
                }
            }else if(numbers[i] == 3 || numbers[i] == 6 || numbers[i] == 9){
                answer+= "R";
                if(numbers[i] == 3){
                    right[0] = 0;
                    right[1] = 2;
                }else if(numbers[i] == 6){
                    right[0] = 1;
                    right[1] = 2;
                }else if(numbers[i] == 9){
                    right[0] = 2;
                    right[1] = 2;
                }
            }else if(numbers[i] == 2 || numbers[i] == 5 || numbers[i] == 8 || numbers[i] == 0){
                if(numbers[i] == 2){
                    Lsum = Math.abs(left[0] - 0) + Math.abs(left[1] - 1);
                    Rsum = Math.abs(right[0] - 0) + Math.abs(right[1] - 1);
                    if(Lsum < Rsum){
                        answer += "L";
                        left[0] = 0;
                        left[1] = 1;
                    }else if(Lsum > Rsum){
                        answer += "R";
                        right[0] = 0;
                        right[1] = 1;
                    }else{
                        if(hand.equals("left")){
                            answer+= "L";
                            left[0] = 0;
                            left[1] = 1;
                        }else{
                            answer += "R";
                            right[0] = 0;
                            right[1] = 1;
                        }
                    }
                }else if(numbers[i] == 5){
                    Lsum = Math.abs(left[0] - 1) + Math.abs(left[1] - 1);
                    Rsum = Math.abs(right[0] - 1) + Math.abs(right[1] - 1);
                    if(Lsum < Rsum){
                        answer += "L";
                        left[0] = 1;
                        left[1] = 1;
                    }else if(Lsum > Rsum){
                        answer += "R";
                        right[0] = 1;
                        right[1] = 1;
                    }else{
                        if(hand.equals("left")){
                            answer+= "L";
                            left[0] = 1;
                            left[1] = 1;
                        }else{
                            answer += "R";
                            right[0] = 1;
                            right[1] = 1;
                        }
                    }
                }else if(numbers[i] == 8){
                    Lsum = Math.abs(left[0] - 2) + Math.abs(left[1] - 1);
                    Rsum = Math.abs(right[0] - 2) + Math.abs(right[1] - 1);
                    if(Lsum < Rsum){
                        answer += "L";
                        left[0] = 2;
                        left[1] = 1;
                    }else if(Lsum > Rsum){
                        answer += "R";
                        right[0] = 2;
                        right[1] = 1;
                    }else{
                        if(hand.equals("left")){
                            answer+= "L";
                            left[0] = 2;
                            left[1] = 1;
                        }else{
                            answer += "R";
                            right[0] = 2;
                            right[1] = 1;
                        }
                    }
                }else if(numbers[i] == 0){
                    Lsum = Math.abs(left[0] - 3) + Math.abs(left[1] - 1);
                    Rsum = Math.abs(right[0] - 3) + Math.abs(right[1] - 1);
                    if(Lsum < Rsum){
                        answer += "L";
                        left[0] = 3;
                        left[1] = 1;
                    }else if(Lsum > Rsum){
                        answer += "R";
                        right[0] = 3;
                        right[1] = 1;
                    }else{
                        if(hand.equals("left")){
                            answer+= "L";
                            left[0] = 3;
                            left[1] = 1;
                        }else{
                            answer += "R";
                            right[0] = 3;
                            right[1] = 1;
                        }
                    }
                }
                
            }
            
        }
        return answer;
    }
}
