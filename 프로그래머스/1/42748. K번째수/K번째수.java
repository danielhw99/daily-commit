import java.util.Arrays;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int[] answer = new int[commands.length];
        int count = 0;
        
        for (int[] set:commands){
            int i = set[0];
            int j = set[1];
            int k = set[2];
            int[] temp = Arrays.copyOfRange(array, i-1, j);
            Arrays.sort(temp);
            answer[count] = temp[k-1];
            count++;
        }
        
        return answer;
    }
}