package hosp;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JButton;

public class DepartmentPage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public DepartmentPage(String departmentName, String[] hospitals, String[] doctors, String[] dates) {
        setTitle(departmentName);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 290, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblHospital = new JLabel("Hospital:");
        lblHospital.setBounds(42, 30, 61, 14);
        contentPane.add(lblHospital);

        JComboBox<String> cbHospital = new JComboBox<>(hospitals);
        cbHospital.setBounds(113, 26, 145, 21);
        contentPane.add(cbHospital);

        JLabel lblDate = new JLabel("Date:");
        lblDate.setBounds(42, 79, 46, 13);
        contentPane.add(lblDate);

        JComboBox<String> cbDate = new JComboBox<>(dates);
        cbDate.setBounds(113, 74, 145, 21);
        contentPane.add(cbDate);

        JLabel lblDoctor = new JLabel("Doctor:");
        lblDoctor.setBounds(42, 128, 61, 13);
        contentPane.add(lblDoctor);

        JComboBox<String> cbDoctor = new JComboBox<>(doctors);
        cbDoctor.setBounds(113, 123, 145, 21);
        contentPane.add(cbDoctor);

        JButton btnSave = new JButton("SAVE");
        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Patient.allPatients.isEmpty()) {
                    JOptionPane.showMessageDialog(contentPane,
                        "Please save patient information first!",
                        "No Patient Found", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Patient lastPatient = Patient.allPatients.get(Patient.allPatients.size() - 1);

                if (lastPatient.hasAppointment()) {
                    JOptionPane.showMessageDialog(contentPane,
                        "This patient already has an appointment!",
                        "Duplicate Appointment", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String hospital = (String) cbHospital.getSelectedItem();
                String date = (String) cbDate.getSelectedItem();
                String doctor = (String) cbDoctor.getSelectedItem();

                lastPatient.setAppointment(hospital, doctor, date, departmentName);

                JOptionPane.showMessageDialog(contentPane,
                    "Appointment saved!\n\nDepartment: " + departmentName +
                    "\nHospital: " + hospital +
                    "\nDoctor: " + doctor +
                    "\nDate: " + date);
            }
        });
        btnSave.setBounds(50, 174, 88, 22);
        contentPane.add(btnSave);

        JButton btnAppointment = new JButton("View Appointments");
        btnAppointment.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AppointmentPage app = new AppointmentPage();
                app.setVisible(true);
            }
        });
        btnAppointment.setBounds(50, 206, 160, 22);
        contentPane.add(btnAppointment);
    }
}
