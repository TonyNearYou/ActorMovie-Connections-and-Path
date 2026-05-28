import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


public class Actormovie {
	static int[] track;
	
	public static void main(String[] args)
	{
		 long startTime = System.currentTimeMillis();
	        File file = new File("docs/ActorsMovies");

	        ArrayList<Actor> acts = new ArrayList<Actor>();

	        try {
	        	Scanner scanner = new Scanner(file);
	        	Actor cur = null;
	        	while (scanner.hasNextLine()) {
	        	    String line = scanner.nextLine();
	        	    if (line.startsWith("\t")) {
	        	        if (cur != null) {
	        	            cur.addMovie(line.trim());
	        	        }
	        	    } else {
	        	        if (cur != null) {
	        	            acts.add(cur);
	        	            cur = null;
	        	        }
	        	        int index = line.lastIndexOf("(");
	        	        if (index != -1) {
	        	            String name = line.substring(0, index).trim();
	        	            String id = line.substring(index).trim();
	        	            cur = new Actor(name, id);
	        	        } else if (!line.isBlank()) {
	        	            cur = new Actor(line.trim(), "");
	        	        }
	        	    }
	        	    
	        	}
	        	if (cur != null) {
	        		acts.add(cur);
	        	}
	        	scanner.close();
	        } catch (FileNotFoundException e) 
	        {
	            e.printStackTrace();
	        }
	        ArrayList<Movie> movie = convertToMovies(acts);
	        System.out.println("Took " + String.valueOf(System.currentTimeMillis() - startTime) + " ms to read file");
	        
	        startTime = System.currentTimeMillis();
	        
	        ActorMovieGraph graph = new ActorMovieGraph(acts.size());
	        graph.loadVertices(acts);
	        
	        for (Movie m : movie) {
	            ArrayList<Actor> ac = m.getActors();
	            
	            for (int i = 0; i < ac.size(); i++) {
	                for (int j = i + 1; j < ac.size(); j++) {
	                    graph.setEdge(ac.get(i).getIndex(), ac.get(j).getIndex(), 1);
	                }
	            }
	        }
	        
	       System.out.println("Took " + String.valueOf(System.currentTimeMillis() - startTime) + " ms to create Graph");
	       System.out.println(graph.e());
	       String a = "";
	       Scanner scan = new Scanner(System.in);
	       
	       do
	       {
	    	   
	       String act1 = getActor(acts);
	       String act2 = getActor(acts);	        
	       
	       startTime = System.currentTimeMillis();
	       
	       ArrayList<Integer> path = getPath(graph, graph.getIndex(act1), graph.getIndex(act2));
	       if (path.size() == 0) {
	           System.out.println("No path exists!");
	       } else if (graph.getIndex(act1) == graph.getIndex(act2)) {
	           System.out.println("Same actor!");
	       } else {
	           printPath(graph, path, movie);
	       }
	       
	       System.out.println("Took " + String.valueOf(System.currentTimeMillis() - startTime) + " ms to find path");
	       System.out.println("Would you like to quit? ('y' to quit, anyhting else to continue)");
	       a = scan.nextLine();
	       } while(!a.equals("y"));
	}
	
	
	//---------------------------------------------------------------------
	
	
	
	static void printPath(ActorMovieGraph g, ArrayList<Integer> path, ArrayList<Movie> movies) {
	    System.out.println("Distance: " + (path.size() - 1));
	    for (int i = 0; i < path.size() - 1; i++) {
	        String actorA = g.getName(path.get(i)); 
	        String actorB = g.getName(path.get(i + 1));
	        String shared = findSharedMovie(actorA, actorB, movies);
	        System.out.println(actorA + " -> " + actorB + " (via: " + shared + ")");
	    }

	}

	static String findSharedMovie(String a, String b, ArrayList<Movie> movies) {
	    for (int i = 0; i < movies.size(); i++) {
	        ArrayList<Actor> cast = movies.get(i).getActors();
	        boolean hasA = false, hasB = false;
	        for (int j = 0; j < cast.size(); j++) {
	            if (cast.get(j).getName().equals(a)) hasA = true;
	            if (cast.get(j).getName().equals(b)) hasB = true;
	        }
	        if (hasA && hasB) return movies.get(i).getName();
	    }
	    return "unknown";
	}
	
	public static ArrayList<Movie> convertToMovies(ArrayList<Actor> actors) {
	    ArrayList<Movie> movies = new ArrayList<>();

	    for (int i = 0; i < actors.size(); i++) {
	        Actor actor = actors.get(i);
	        actor.setIndex(i);

	        for (int j = 0; j < actor.getMovies().size(); j++) {
	            String movieName = actor.getMovies().get(j);

	            int lo = 0, hi = movies.size() - 1, pos = -1;
	            while (lo <= hi) {
	                int mid = (lo + hi) / 2;
	                int cmp = movies.get(mid).getName().compareTo(movieName);
	                if (cmp == 0) 
	                { 
	                	pos = mid; break; 
	                	}
	                else if (cmp < 0) lo = mid + 1;
	                else hi = mid - 1;
	            }

	            if (pos != -1) {
	                movies.get(pos).addActor(actor); 
	            } else {
	                Movie m = new Movie(movieName);
	                m.addActor(actor); 
	                movies.add(lo, m);
	            }
	        }
	    }
	    return movies;
	}
	
	static String getActor(ArrayList<Actor> acts)
	{
		 String a = "";
	        Scanner scan = new Scanner(System.in);
	        
	        System.out.println("Enter string:");
	        a = scan.nextLine();
	        
	        ArrayList<ActorDistance> possible = ListMovies.list(acts, a);
	        
	        
	        System.out.println("Closest matches:");
         for (int i = 0; i < possible.size(); i++) {
             ActorDistance ad = possible.get(i);
             System.out.println("(" + i + ") " + ad.getActor().getName() + " " + ad.getActor().getId() + " " + ad.getD());
         }
         
         System.out.println("Enter choice:"); 
         String choiceStr = scan.nextLine();
        
         int choice = Integer.parseInt(choiceStr);
         
         return possible.get(choice).getActor().getName();
	}
	
	//From Lab 9
	static ArrayList<Integer> getPath(Graph G, int v, int c)
	{
	    ArrayList<Integer> answer = new ArrayList<Integer>();
	    BFS(G, v);
	    
	    if (track[c] != -1)
	    {
	        int tracker = c;
	        while (tracker != v)
	        {
	            answer.add(tracker);
	            tracker = track[tracker];
	        }
	        answer.add(v); 
	    }
	    
	    return answer;
	}
	
	 /** Breadth first (queue-based) search */
	  static void BFS(Graph G, int start) {
		  for (int i = 0; i < G.n(); i++)
		        G.setMark(i, 0);
		  
	    ArrayDeque<Integer> Q = new ArrayDeque<Integer>(); // Use deque as queue.
	    Q.addLast(start);
	    G.setMark(start, 1);
	    int d = 0;
	    track = new int[G.n()];
	    for (int i = 0;  i < G.n(); i++)
	    	track[i] = -1;
	    
	    track[start] = 0;
	    
	    while (Q.size() > 0) 
	    { // Process each vertex on Q
	      ++d;
	      int v = Q.removeFirst();
	      PreVisit(G, v); // Take appropriate action
	      for (int w = G.first(v); w < G.n(); w = G.next(v, w))
	      {
	        if (G.getMark(w) == 0) 
	        { // Put neighbors on Q
	        	{
	        		G.setMark(w, G.getMark(v) + 1);
	        		track[w] = v;
	        	}
	          Q.addLast(w);
	        }
	        PostVisit(G, v); // Take appropriate action
	      }
	    }
	  }

	  static void PreVisit(Graph G, int v) {
	    //System.out.println("");
	  }

	  static void PostVisit(Graph G, int v) {
	    //System.out.println("");
	  }
}
