package hosp;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JScrollPane;

public class AppointmentPage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    DefaultListModel<String> modPersonal = new DefaultListModel<>();
    DefaultListModel<String> modAppointment = new DefaultListModel<>();

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AppointmentPage frame = new AppointmentPage();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public AppointmentPage() {
        setTitle("Appointment List");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 460, 360);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblPersonal = new JLabel("Patient Info");
        lblPersonal.setBounds(20, 10, 100, 16);
        contentPane.add(lblPersonal);

        JList<String> listPersonal = new JList<>(modPersonal);
        JScrollPane scrollPersonal = new JScrollPane(listPersonal);
        scrollPersonal.setBounds(20, 36, 185, 230);
        contentPane.add(scrollPersonal);

        JLabel lblAppointment = new JLabel("Appointment Info");
        lblAppointment.setBounds(230, 10, 150, 16);
        contentPane.add(lblAppointment);

        JList<String> listAppointment = new JList<>(modAppointment);
        JScrollPane scrollAppointment = new JScrollPane(listAppointment);
        scrollAppointment.setBounds(230, 36, 200, 230);
        contentPane.add(scrollAppointment);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadData();
            }
        });
        btnRefresh.setBounds(20, 280, 100, 26);
        contentPane.add(btnRefresh);

        JButton btnClear = new JButton("Clear");
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modPersonal.clear();
                modAppointment.clear();
            }
        });
        btnClear.setBounds(130, 280, 100, 26);
        contentPane.add(btnClear);

        // Sayfa açılınca otomatik yükle
        loadData();
    }

    private void loadData() {
        modPersonal.clear();
        modAppointment.clear();

        if (Patient.allPatients.isEmpty()) {
            modPersonal.addElement("No patients yet.");
            modAppointment.addElement("No appointments yet.");
            return;
        }

        for (Patient pat : Patient.allPatients) {
            // Kişisel bilgi — sadece dolu olanlar
            if (pat.name != null) {
                modPersonal.addElement("─────────────");
                modPersonal.addElement("ID: " + pat.id);
                modPersonal.addElement("Name: " + pat.name + " " + pat.surname);
                modPersonal.addElement("Age: " + pat.age);
                modPersonal.addElement("Gender: " + pat.gender);
            }

            // Randevu bilgisi — aynı nesneye bağlı
            if (pat.hasAppointment()) {
                modAppointment.addElement("─────────────");
                modAppointment.addElement("Dept: " + pat.department);
                modAppointment.addElement("Hospital: " + pat.hospital);
                modAppointment.addElement("Doctor: " + pat.doctor);
                modAppointment.addElement("Date: " + pat.date);
            } else if (pat.name != null) {
                modAppointment.addElement("─────────────");
                modAppointment.addElement("(no appointment)");
                modAppointment.addElement(" ");
                modAppointment.addElement(" ");
                modAppointment.addElement(" ");
            }
        }
    }
}
