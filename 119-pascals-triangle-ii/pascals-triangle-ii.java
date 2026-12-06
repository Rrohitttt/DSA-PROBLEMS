import java.util.*;
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        long ans = 1;
        row.add(1);
        int n = rowIndex;
        for (int col = 1; col <= n; col++) {
            ans = ans * (n - col+1);
            ans = ans / col;
            row.add((int) ans);
        }
        return row;
    }
}