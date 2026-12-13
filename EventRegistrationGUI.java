import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EventRegistrationGUI extends JFrame {

    private JTextField name = new JTextField();
    private JTextField contact = new JTextField();

    private JComboBox<String> event = new JComboBox<>(
        new String[]{"IT Seminar", "Sports Fest", "School Concert"}
    );

    private DefaultTableModel model = new DefaultTableModel(
        new String[]{"Ticket", "Name", "Contact", "Event", "Status"}, 0
    );

    private JTable table = new JTable(model);

    private RegistrationManager manager = new RegistrationManager();
    private AttendanceManager attendance = new AttendanceManager();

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

        JPanel b = new JPanel();

        b.add(add);
        b.add(del);
        b.add(attend);

        add(p, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(b, BorderLayout.SOUTH);

        // REGISTER BUTTON
        add.addActionListener(e -> {

            if (name.getText().trim().isEmpty() ||
                contact.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Fill all fields!");

            } else {

                Participant participant = manager.register(
                    name.getText().trim(),
                    contact.getText().trim(),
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
            }
        });

        // DELETE BUTTON
        del.addActionListener(e -> {

            int r = table.getSelectedRow();

            if (r >= 0) {
                manager.delete(r);
                model.removeRow(r);
            } else {
                JOptionPane.showMessageDialog(this, "Select a row!");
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
                JOptionPane.showMessageDialog(this, "Select a row!");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
