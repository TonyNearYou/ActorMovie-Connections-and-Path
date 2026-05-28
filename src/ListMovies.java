import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ListMovies {
	public static ArrayList<ActorDistance> list(ArrayList<Actor> in, String s)
	{
		MinHeap<ActorDistance> holder = new MinHeap<ActorDistance>();
        for (Actor b : in) {
            int distance = minDistance(s, b);
            holder.insert(new ActorDistance(b, distance));
        }

        ArrayList<ActorDistance> solutions = new ArrayList<ActorDistance>();
        int n = holder.heapsize();
        for (int i = 0; i < 10 && i < n; i++)
            solutions.add(holder.removeMin());
            
        insertionSort(solutions);
        return solutions;
	}
	
	public static int minDistance(String a, Actor b) {
	    String bName = b.getName();
	    int m = a.length();
	    int n = bName.length();

	    int[][] dp = new int[m + 1][n + 1];

	    for (int i = 0; i <= m; i++) dp[i][0] = i;
	    for (int j = 0; j <= n; j++) dp[0][j] = j;

	    for (int i = 1; i <= m; i++) {
	        for (int j = 1; j <= n; j++) {

	            int cost = (a.charAt(i - 1) == bName.charAt(j - 1)) ? 0 : 1;

	            dp[i][j] = Math.min(Math.min(
	                dp[i - 1][j] + 1,    
	                dp[i][j - 1] + 1),  
	                dp[i - 1][j - 1] + cost);

	            if (i > 1 && j > 1 && 
	                a.charAt(i - 1) == bName.charAt(j - 2) && 
	                a.charAt(i - 2) == bName.charAt(j - 1)) {
	                dp[i][j] = Math.min(dp[i][j], dp[i - 2][j - 2] + 1);
	            }
	        }
	    }
	    return dp[m][n];
	}
	
	public static void insertionSort(ArrayList<ActorDistance> list) 
	{
	    for (int i = 1; i < list.size(); i++)
	    {
	        ActorDistance key = list.get(i);
	        int j = i - 1;
	        
	        while (j >= 0 && list.get(j).compareTo(key) > 0) 
	        {
	            list.set(j + 1, list.get(j));
	            j = j - 1;
	        }
	        list.set(j + 1, key);
	    }
	}
	
}