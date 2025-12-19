package h1;


	import java.util.ArrayList;

	public class PrioListe {

	    // ArrayList für Patient-Objekte
	    ArrayList<Patient> myList;

	    // Konstruktor
	    public PrioListe() {
	        myList = new ArrayList<Patient>();
	    }

	    // Fügt einen Patienten sortiert nach Priorität ein
	    public void addPatient(Patient p) {

	        // Falls Liste leer ist
	        if (myList.isEmpty()) {
	            myList.add(p);
	            return;
	        }

	        // Passende Position suchen
	        for (int i = 0; i < myList.size(); i++) {
	            if (p.prio < myList.get(i).prio) {
	                myList.add(i, p);
	                return;
	            }
	        }

	        // Falls p die größte Priorität hat, ans Ende anhängen
	        myList.add(p);
	    }

	    // Gibt den nächsten Patienten zurück und entfernt ihn aus der Liste
	    public Patient getNextPatient() {
	        if (myList.isEmpty()) {
	            return null;
	        }
	        return myList.remove(0);
	    }

	    // Gibt die Position eines Patienten zurück
	    public int getPosition(Patient p) {
	        return myList.indexOf(p);
	    }
	}


