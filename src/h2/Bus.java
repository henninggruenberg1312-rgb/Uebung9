package h2;



import java.util.ArrayList;

public class Bus {

    // Liste der Passagiere im Bus
    ArrayList<Passenger> passengers;

    // Konstruktor
    public Bus() {
        passengers = new ArrayList<Passenger>();
    }

    // Passagier steigt ein
    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    // Passagiere steigen aus, wenn planned == visited
    private void exitBus() {
        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (p.visited == p.planned) {
                passengers.remove(i);
            }
        }
    }

    // Nächste Haltestelle mit neuen Passagieren
    public void nextStop(Passenger[] boarding) {

        // visited erhöhen
        for (Passenger p : passengers) {
            p.visited++;
        }

        // Aussteigen lassen
        exitBus();

        // Neue Passagiere einsteigen lassen
        for (Passenger p : boarding) {
            passengers.add(p);
        }
    }

    // Nächste Haltestelle ohne neue Passagiere
    public void nextStop() {

        for (Passenger p : passengers) {
            p.visited++;
        }

        exitBus();
    }

    // Findet und entfernt Passagiere ohne Ticket
    public ArrayList<Passenger> findPassengersWithoutTickets() {

        ArrayList<Passenger> removed = new ArrayList<Passenger>();

        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (!p.ticket) {
                removed.add(0, p);
                passengers.remove(i);
            }
        }

        return removed;
    }

    // Passagiere in anderen Bus umsteigen lassen
    public void transferPassengers(Bus otherBus, String[] passengerNames) {

        for (String name : passengerNames) {
            for (int i = 0; i < passengers.size(); i++) {
                if (passengers.get(i).name.equals(name)) {
                    Passenger p = passengers.remove(i);
                    otherBus.enterBus(p);
                    break;
                }
            }
        }
    }
}



