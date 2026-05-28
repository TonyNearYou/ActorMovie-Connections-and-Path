//Actordistance class used to find distance between an actor and target actor
//Used in list movies in order to find closest matches to user input
public class ActorDistance implements Comparable<ActorDistance> {
	Actor a;
	int d;
	
	public ActorDistance(Actor in, int ind)
	{
		a = in;
		d = ind;
	}
	
	public int getD()
	{
		return d;
	}
	
	public Actor getActor()
	{
		return a;
	}
	
	public int compareTo(ActorDistance m) 
	{
		return Integer.compare(this.d, m.d);
	}
}
