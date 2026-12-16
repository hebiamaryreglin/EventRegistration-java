public class Participant {
    private int ticket;
    private String name;
    private String contact;
    private String event;
    private String status;

    public Participant(int ticket, String name, String contact, String event) {
        this.ticket = ticket;
        this.name = name;
        this.contact = contact;
        this.event = event;
        this.status = "Not Attended";
    }

    public int getTicket() {
        return ticket;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public String getEvent() {
        return event;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
    this.status = status;
}

public void setName(String name) {
    this.name = name;
}

public void setContact(String contact) {
    this.contact = contact;
}
}
