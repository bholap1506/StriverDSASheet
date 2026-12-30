import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * L16_M_Coloring_Problem
 * Given an undirected graph consisting of V vertices numbered from 0 to V - 1,
 * represented by an adjacency list adj[][], and an integer m, check whether 
 * the graph can be colored using at most m different colors such that no two 
 * adjacent vertices have the same color.
 * Note: The graph may be connected or disconnected.
 * Examples:
 *  Input: adj[][] = [[1, 3, 2], [0, 3], [3, 0], [1, 2, 0]], m = 3
 *  Output: true
 * Explanation: It is possible to color the given graph using 3 colors, 
 * for example, one of the possible ways vertices can be colored as follows:
 */
public class L16_M_Coloring_Problem {

    private static boolean isSafe(int node, int col, List<List<Integer>> adj, int[] color) {

        for (int neighbor : adj.get(node)) {
            if (color[neighbor] == col)  {
                return false;
            }
        }
        return  true;
    }

    public static boolean solve(int node, int[] color, List<List<Integer>> adj, int m) {

        if (node == m) {
            return true;
        }

        for (int c = 1; c <= m; c++) {
            
            // if is Safe
            if(isSafe(node, c, adj, color)) {
              
                // Assign color
                color[node] = c;

                // move to the Next Node
                if (solve(node+1, color, adj, m)) {
                    return true;
                }

                // backtrack
                color[node] = 0;
            }
            
        }
        
        return false;
    }

    public static boolean graphColoring(List<List<Integer>> adj, int m) {
        // code here
        int n = adj.size();
        int[] color = new int[n];
        // start, colArr, adj, noOfColor
        return solve(0, color, adj, m);
        
        
    }
    public static void main(String[] args) {
        List<List<Integer>> adj = new ArrayList<>();
        adj.add(new ArrayList<>(Arrays.asList(1, 2, 3)));
        adj.add(List.of(0, 3));
        adj.add(new ArrayList<>(Arrays.asList(3, 0)));
        adj.add(List.of(1, 2, 3));
        int m = 3;

        System.out.println("adj: " + adj);
        System.out.println("m: " + m);

        boolean ans = graphColoring(adj, m);
        System.out.println(ans);

    }

    
}