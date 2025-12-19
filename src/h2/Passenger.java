package h2;

public class Passenger {


	    String name;
	    int planned;
	    int visited;
	    boolean ticket;

	    // Konstruktor
	    public Passenger(String name, int planned, boolean ticket) {
	        this.name = name;
	        this.planned = planned;
	        this.ticket = ticket;
	        this.visited = 0;
	    }
	}


