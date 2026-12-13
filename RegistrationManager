import java.util.ArrayList;

public class RegistrationManager {

    private ArrayList<Participant> participants = new ArrayList<>();
    private int ticket = 1001;

    public Participant register(String name, String contact, String event) {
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
