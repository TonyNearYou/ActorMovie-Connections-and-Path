
import java.util.ArrayList;
//Adjency list implementation of a graph, storing actors as vertices and movies as edges.
//For this implementation, there is no weight to the edges
public class ActorMovieGraph implements Graph{
    private ArrayList<ArrayList<int[]>> list; 
    public int[] mark;
    private int numEdges;
    public int numVertices;
    private ArrayList<String> vertices;
    
    public ActorMovieGraph() {
    	numVertices = 0;
    	numEdges = 0;
    	mark = new int[60000000]; //set to some arbritrary large number to avoid out of bounds error, will only use first 50000000
    	list = new ArrayList<ArrayList<int[]>>();
    	vertices = new ArrayList<String>();
    }
    
    public ActorMovieGraph(int n) {
        Init(n);
    }
    
    public void Init(int n) {
        numVertices = n;
        numEdges = 0;
        mark = new int[n];
        list = new ArrayList<>();
        vertices = new ArrayList<String>(n);
        for (int i = 0; i < n; i++) {
            mark[i] = 0;
            list.add(new ArrayList<>());
        }
    }
    
    public void loadVertices(ArrayList<Actor> actors) {
        for (int i = 0; i < actors.size(); i++) {
            vertices.add(actors.get(i).getName());
        }
    }

    public int addVertex(String s) {
        vertices.add(s);
        list.add(new ArrayList<>());
        numVertices++;
        return numVertices - 1;
    }
    
    public String getName(int idx) { 
    	return vertices.get(idx); 
    	}
    
    public int getIndex(String name) {
        for (int i = 0; i < vertices.size(); i++) {
            if (vertices.get(i).equals(name)) return i;
        }
        return -1;
    }
    
    public int n() { 
    	return numVertices; 
    }

    public int e() { 
    	return numEdges; 
    }

    public int first(int v) {
        if (list.get(v).isEmpty()) return numVertices; // sentinel
        return list.get(v).get(0)[0];                 // first neighbor's index
    }

    public int next(int v, int w) {
        ArrayList<int[]> neighbors = list.get(v);
        for (int i = 0; i < neighbors.size() - 1; i++) {
            if (neighbors.get(i)[0] == w) {
                return neighbors.get(i + 1)[0]; // return the one after w
            }
        }
        return numVertices; // w was last, no next neighbor
    }

    public void setEdge(int i, int j, int wght) {
        if (wght == 0) { 
        	delEdge(i, j);
        	return; 
        }

        // Update if edge already exists
        ArrayList<int[]> iNeighbors = list.get(i);
        for (int k = 0; k < iNeighbors.size(); k++) {
            if (iNeighbors.get(k)[0] == j) {
                iNeighbors.get(k)[1] = wght;
                list.get(j).get(findInList(list.get(j), i))[1] = wght;
                return;
            }
        }

        // New edge
        list.get(i).add(new int[]{j, wght});
        list.get(j).add(new int[]{i, wght});
        numEdges++;
    }

    public void delEdge(int i, int j) {
        int iIdx = findInList(list.get(i), j);
        int jIdx = findInList(list.get(j), i);
        if (iIdx == -1) return; // edge doesn't exist

        list.get(i).remove(iIdx);
        list.get(j).remove(jIdx);
        numEdges--;
    }

    public boolean isEdge(int i, int j) {
        return findInList(list.get(i), j) != -1;
    }

    public int weight(int i, int j) {
        int idx = findInList(list.get(i), j);
        if (idx == -1) return 0;
        return list.get(i).get(idx)[1];
    }

    public void setMark(int v, int val) {
    	mark[v] = val; 
    }

    
    public int getMark(int v) { 
    	return mark[v]; 
    }

    // Helper: find index of neighbor w in a neighbor list
    private int findInList(ArrayList<int[]> neighbors, int w) {
        for (int i = 0; i < neighbors.size(); i++) {
            if (neighbors.get(i)[0] == w) return i;
        }
        return -1;
    }
}

