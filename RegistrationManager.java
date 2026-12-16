import java.util.ArrayList;

public class RegistrationManager {

    private ArrayList<Participant> participants = new ArrayList<>();
    private int ticket = 1001;

    public Participant register(String name, String contact, String event) {

    if (getEventCount(event) >= getEventCapacity(event)) {
        throw new IllegalArgumentException(
            "Sorry! This event has reached its maximum capacity."
        );
    }

    Participant p = new Participant(ticket++, name, contact, event);
    participants.add(p);
    return p;
}

    public void delete(int index) {
        if (index >= 0 && index < participants.size()) {
            participants.remove(index);
        }
    }

    public Participant getParticipant(int index) {
        return participants.get(index);
    }

    public int getTotalParticipants() {
        return participants.size();

        
    }
}
// EVENT CAPACITY
public int getEventCapacity(String event) {

    switch (event) {
        case "Intrams":
            return 100;

        case "Volley ball":
            return 100;

        case "School Concert":
            return 250;

        default:
            return 0;
    }
}

// COUNT PARTICIPANTS PER EVENT
public int getEventCount(String event) {

    int count = 0;

    for (Participant p : participants) {
        if (p.getEvent().equals(event)) {
            count++;
        }
    }

    return count;
}

// COUNT ATTENDED
public int getAttendedCount() {

    int count = 0;

    for (Participant p : participants) {
        if (p.getStatus().equals("Attended")) {
            count++;
        }
    }

    return count;
}

// COUNT NOT ATTENDED
public int getNotAttendedCount() {

    int count = 0;

    for (Participant p : participants) {
        if (p.getStatus().equals("Not Attended")) {
            count++;
        }
    }

    return count;
}
