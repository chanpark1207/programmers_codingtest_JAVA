// 문제 : NxN 크키에 1x1크기의 인형이 무작위로 들었을때 moves에 적힌 순서대로 인형을 뽑는다(위에서 부터)
// 뽑은 순서대로 길쭉한 바구니에 담는데 같은 인형이 이어지면 없어진다.
// 몇개의 인형이 없어졌는지 구하시오

// 굉장히 굉장히 오래걸렸다.
// 처음에 2차원 배열에 접근하는데 [][]에서 앞쪽이 층수인줄 알고 틀린걸 찾는데 오래걸렸다..
// 같은 인형인지 확인하는 부분에서 리스트가 처음에 비어있을때는 무조건 else가는데 이걸 체크하지 못했다.
// 인형을 뽑으면 통에 남아있으면 안되는데 그 부분도 찾는데 조금 오래걸렸다. 

// 다른 사람의 풀이를 찾아보던중 스택을 사용하면 더 접근하기 쉽다는것을 알게됨..

// 코드
import java.util.*;

class Solution {
    public int solution(int[][] board, int[] moves) {
        int answer = 0;
        ArrayList<Integer> al = new ArrayList<>();
        for(int i = 0; i < moves.length; i++){
            for(int j = 0; j < board.length; j++){
                if(board[j][moves[i]-1] != 0){
                    if(al.size() != 0 && board[j][moves[i]-1] == al.get(al.size()-1)){
                        al.remove(al.size()-1);
                        answer += 2;
                        board[j][moves[i]-1] = 0;
                    }else{
                        al.add(board[j][moves[i]-1]);
                        board[j][moves[i]-1] = 0;
                    }
                    
                    
                    j = board.length;
                }   
            }
        }
        
        return answer;
    }
}
