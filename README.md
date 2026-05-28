# Actor connection and path finder 
* A Java based application that finds a path that connects 2 actors based on the movies they have appeared in. This is based off the "Small world" premise, where any 2 individuals can be connected through a line of connections. 

## Features
* **Graph-based search** - implementation of a Breadth First Search in order to construct a path between 2 actors
* **User input matching** - implementation of Levenshtein distance dynamic programming algorithm to find the 10 closest matches to use input.

# Implementations

## Graph
* An **adjenecy list** graph was used where vertices represent actors and edges represent if they are connected through another actor through a movie. 
* BFS search was used in order to find a path of actors from actor A to actor B.

## Movie and Actor Class
* Actor class holds a single actor, along with all the information pertaining to that actor. 
* Movie class holds a single movie, along with a list of all actors that appeared in that movie.
* Note that for both, they only hold a list of Strings to track the other (Actor has a String list of movies and vice versa)
* A list of Actors was used to add vertices to the graph, while a list of movies were used to add edges.
* When given a path from BFS, a connecting movie is found by finding a similar movie in the list of movies between 2 actors.

## ListMovies
* Utilizes a dynamic programming approach to return a list of the 10 closest actors by name to the one
* Uses min heap to keep track of distances wtih respect to user input.  

## System requirements
* Java Developmint kit (JDK) 8 or higher
* An IDE (such as Eclipse) or terminal access

## Running program
* 1. Either extract source files, or clone the repository 
* 2. Make sure that ShortActorsMovies is placed in designated project directory
* 3. Compile and run Actormovie.java