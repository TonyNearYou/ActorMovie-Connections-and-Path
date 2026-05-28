import java.util.ArrayList;
public class Movie {
    private String name;
    private ArrayList<Actor> actors;

    public Movie(String name) {
        this.name = name;
        this.actors = new ArrayList<>();
    }

    public void addActor(Actor actor) {
        for (int i = 0; i < actors.size(); i++) {
            if (actors.get(i).getName().equals(actor.getName())) return; // no duplicates
        }
        actors.add(actor);
    }

    public String getName() { 
    	return name; 
    	}
    
    public ArrayList<Actor> getActors() { 
    	return actors; 
    	}
}