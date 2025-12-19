package h2;

import java.util.ArrayList;
import java.util.Iterator;

public class Bus {
   
    public ArrayList<Passenger> passengers;

   
    public Bus() {
        this.passengers = new ArrayList<>();
    }

    
    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    
    private void exitBus() {
        
        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (p.visited == p.planned) {
                passengers.remove(i); 
            }
        }
    }

    
    public void nextStop(Passenger[] boarding) {
        
        for (Passenger p : passengers) {
            p.visited++;
        }

        
        exitBus();

        
        for (Passenger p : boarding) {
            passengers.add(p);
        }
    }

    
    public void nextStop() {
        
        nextStop(new Passenger[0]);
    }

    
    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> kickedOut = new ArrayList<>();
        
        Iterator<Passenger> it = passengers.iterator();
        while (it.hasNext()) {
            Passenger p = it.next();
            if (!p.ticket) {
                kickedOut.add(p); 
                it.remove();      
            }
        }
        
        return kickedOut; 
    }

   
    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        
        Iterator<Passenger> it = passengers.iterator();
        
        while (it.hasNext()) {
            Passenger p = it.next();
            
            
            boolean shouldTransfer = false;
            for (String name : passengerNames) {
                if (p.name.equals(name)) {
                    shouldTransfer = true;
                    break;
                }
            }

            if (shouldTransfer) {
                otherBus.enterBus(p); 
                it.remove();          
            }
        }
    }
}