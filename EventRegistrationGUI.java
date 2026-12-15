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
       });
        // UPDATE BUTTON
        update.addActionListener(e -> {
       });
       // REPORT BUTTON
       report.addActionListener(e -> {
      });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
