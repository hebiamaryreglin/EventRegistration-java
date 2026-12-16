import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class EventRegistrationGUI extends JFrame {

    private JTextField name = new JTextField();
    private JTextField contact = new JTextField();

    private JComboBox<String> event = new JComboBox<>(
        new String[]{"IT Seminar", "Intrams", "School Concert"}
    );

    private DefaultTableModel model = new DefaultTableModel(
        new String[]{"Ticket", "Name", "Contact", "Event", "Status"}, 0
    );

    private JTable table = new JTable(model);

    private RegistrationManager manager = new RegistrationManager();
    private AttendanceManager attendance = new AttendanceManager();

    private int lastSelectedRow = -1; // Tracks the previously clicked row

    public EventRegistrationGUI() {

        setTitle("Event Registration");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel p = new JPanel(new GridLayout(3, 2, 5, 5));

        p.add(new JLabel("Name:"));
        p.add(name);

        p.add(new JLabel("Contact:"));
        p.add(contact);

        p.add(new JLabel("Event:"));
        p.add(event);

        JButton add = new JButton("Register");
        JButton del = new JButton("Delete");
        JButton attend = new JButton("Attendance");
        // NEW BUTTONS
        JButton search = new JButton("Search");
        JButton update = new JButton("Update");
        JButton report = new JButton("Report");

        

        JPanel b = new JPanel();

        b.add(add);
        b.add(del);
        b.add(attend);
        b.add(search);
        b.add(update);
        b.add(report);
        JScrollPane scrollPane = new JScrollPane(table);

        add(p, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(b, BorderLayout.SOUTH);

        // TOGGLE SELECTION (Click once to select, click again or click empty space to unselect)
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int clickedRow = table.rowAtPoint(e.getPoint());
                if (clickedRow == lastSelectedRow) {
                    table.clearSelection();
                    lastSelectedRow = -1;
                } else {
                    lastSelectedRow = clickedRow;
                }
            }
        });

        scrollPane.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                table.clearSelection();
                lastSelectedRow = -1;
            }
        });

        // REGISTER BUTTON
        add.addActionListener(e -> {

            if (name.getText().trim().isEmpty() ||
                contact.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please fill out all required fields before registering.");

            } else {

                try {
                    String nameInput = name.getText().trim();
                    String contactInput = contact.getText().trim();

                    boolean invalidName = !nameInput.matches("[a-zA-Z\\s.-]+");
                    boolean invalidContact = !contactInput.matches("\\d+");

                    // Throws exception if BOTH Name and Contact are in the wrong format
                    if (invalidName && invalidContact) {
                        throw new IllegalArgumentException("Invalid name and contact number. Please enter letters for the name and numbers only for the contact.");
                    }

                    // Throws exception if Name contains numbers or invalid characters
                    if (invalidName) {
                        throw new IllegalArgumentException("Invalid name. Please enter letters only.");
                    }

                    // Checks if Contact is a valid number; throws NumberFormatException if letters/characters are entered
                    Long.parseLong(contactInput);

                    if (invalidContact) {
                        throw new NumberFormatException();
                    }

                    Participant participant = manager.register(
                        nameInput,
                        contactInput,
                        (String) event.getSelectedItem()
                    );

                    model.addRow(new Object[]{
                        participant.getTicket(),
                        participant.getName(),
                        participant.getContact(),
                        participant.getEvent(),
                        participant.getStatus()
                    });

                    name.setText("");
                    contact.setText("");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Invalid contact number. Please enter numbers only.",
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE
                    );
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        });

        // DELETE BUTTON
        del.addActionListener(e -> {

            int r = table.getSelectedRow();

            if (r >= 0) {
                manager.delete(r);
                model.removeRow(r);
                lastSelectedRow = -1;
            } else {
                JOptionPane.showMessageDialog(this, "Please select a participant from the list.");
            }
        });

        // ATTENDANCE BUTTON
        attend.addActionListener(e -> {

            int r = table.getSelectedRow();

            if (r >= 0) {

                Participant participant = manager.getParticipant(r);

                attendance.markAttended(participant);

                model.setValueAt("Attended", r, 4);

            } else {
                JOptionPane.showMessageDialog(this, "Please select a participant from the list.");
            }
        });
        // SEARCH BUTTON
        search.addActionListener(e -> {

    String searchInput = JOptionPane.showInputDialog(
        this,
        "Enter Ticket Number or Participant Name:"
    );

    if (searchInput == null || searchInput.trim().isEmpty()) {
        return;
    }

    boolean found = false;

    for (int i = 0; i < model.getRowCount(); i++) {

        String ticket = model.getValueAt(i, 0).toString();
        String participantName = model.getValueAt(i, 1).toString();

        if (ticket.equalsIgnoreCase(searchInput.trim()) ||
            participantName.equalsIgnoreCase(searchInput.trim())) {

            table.setRowSelectionInterval(i, i);
            table.scrollRectToVisible(table.getCellRect(i, 0, true));

            lastSelectedRow = i;

            JOptionPane.showMessageDialog(
                this,
                "Participant found!"
            );

            found = true;
            break;
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(
            this,
            "Participant not found!"
        );
    }

});

        // UPDATE BUTTON
        update.addActionListener(e -> {

    int r = table.getSelectedRow();

    if (r >= 0) {

        Participant participant = manager.getParticipant(r);

        String newName = JOptionPane.showInputDialog(
            this,
            "Enter New Name:",
            participant.getName()
        );

        if (newName == null) {
            return;
        }

        String newContact = JOptionPane.showInputDialog(
            this,
            "Enter New Contact Number:",
            participant.getContact()
        );

        if (newContact == null) {
            return;
        }

        newName = newName.trim();
        newContact = newContact.trim();

        if (newName.isEmpty() || newContact.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill out all fields."
            );

        } else if (!newName.matches("[a-zA-Z\\s.-]+")) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid name. Please enter letters only."
            );

        } else if (!newContact.matches("\\d+")) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid contact number. Please enter numbers only."
            );

        } else {

            participant.setName(newName);
            participant.setContact(newContact);

            model.setValueAt(newName, r, 1);
            model.setValueAt(newContact, r, 2);

            JOptionPane.showMessageDialog(
                this,
                "Participant information updated successfully!"
            );
        }

    } else {

        JOptionPane.showMessageDialog(
            this,
            "Please select a participant from the list."
        );
    }

});

       // REPORT BUTTON
       report.addActionListener(e -> {

    int total = model.getRowCount();
    int attendedCount = 0;
    int notAttendedCount = 0;

    int itSeminarCount = 0;
    int intramsCount = 0;
    int concertCount = 0;

    for (int i = 0; i < model.getRowCount(); i++) {

        String status = model.getValueAt(i, 4).toString();
        String selectedEvent = model.getValueAt(i, 3).toString();

        if (status.equals("Attended")) {
            attendedCount++;
        } else if (status.equals("Not Attended")) {
            notAttendedCount++;
        }

        if (selectedEvent.equals("IT Seminar")) {
            itSeminarCount++;
        } else if (selectedEvent.equals("Intrams")) {
            intramsCount++;
        } else if (selectedEvent.equals("School Concert")) {
            concertCount++;
        }
    }

    JOptionPane.showMessageDialog(
        this,
        "EVENT REGISTRATION REPORT\n\n" +
        "Total Participants: " + total + "\n" +
        "Attended: " + attendedCount + "\n" +
        "Not Attended: " + notAttendedCount + "\n\n" +
        "PARTICIPANTS PER EVENT\n" +
        "IT Seminar: " + itSeminarCount + "\n" +
        "Intrams: " + intramsCount + "\n" +
        "School Concert: " + concertCount,
        "Registration Report",
        JOptionPane.INFORMATION_MESSAGE
    );

});

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
