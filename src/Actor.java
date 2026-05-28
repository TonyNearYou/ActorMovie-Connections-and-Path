import java.util.ArrayList;
//Actor class that stores name, id, and list of movies they appear in. 
//Index is used to keep track of the position in the graph.
public class Actor {
	String name;
	String id;
	int index;
	ArrayList<String> movie;
	
	public Actor()
	{
		
	}
	
	public Actor(String inName, String inId)
	{
		name = inName;
		id = inId;
		movie = new ArrayList<String>();
	}
	
	public void addMovie(String inMovie)
	{
		movie.add(inMovie);
	}
	
	public void setIndex(int i)
	{
		index = i;
	}
	
	public int getIndex()
	{
		return index;
	}
	
	public String getName()
	{
		return name;
	}
	
	public String getId()
	{
		return id;
	}
	
	public ArrayList<String> getMovies()
	{
		return movie;
	}
}
