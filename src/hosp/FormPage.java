package hosp;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JSeparator;

public class FormPage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtSurname;
    private JComboBox<Integer> cbAge;
    private JRadioButton rdbtnFemale;
    private JRadioButton rdbtnMale;
    private ButtonGroup genderGroup;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    FormPage frame = new FormPage();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public FormPage() {
        setTitle("Hospital Appointment System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 430, 360);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // --- Patient Information ---
        JLabel lblInfo = new JLabel("Patient Information");
        lblInfo.setBounds(21, 15, 150, 16);
        contentPane.add(lblInfo);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(21, 46, 46, 13);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(100, 42, 96, 20);
        contentPane.add(txtId);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(21, 76, 46, 13);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(100, 72, 96, 20);
        contentPane.add(txtName);

        JLabel lblSurname = new JLabel("Surname:");
        lblSurname.setBounds(21, 106, 70, 13);
        contentPane.add(lblSurname);

        txtSurname = new JTextField();
        txtSurname.setBounds(100, 102, 96, 20);
        contentPane.add(txtSurname);

        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(21, 136, 46, 13);
        contentPane.add(lblAge);

        cbAge = new JComboBox<>();
        cbAge.setBounds(100, 132, 96, 22);
        for (int i = 0; i < 120; i++) {
            cbAge.addItem(i);
        }
        cbAge.setSelectedItem(30);
        contentPane.add(cbAge);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(21, 175, 57, 13);
        contentPane.add(lblGender);

        rdbtnFemale = new JRadioButton("Female");
        rdbtnFemale.setBounds(100, 170, 80, 22);
        rdbtnFemale.setActionCommand("Female");
        contentPane.add(rdbtnFemale);

        rdbtnMale = new JRadioButton("Male");
        rdbtnMale.setBounds(100, 192, 80, 22);
        rdbtnMale.setActionCommand("Male");
        contentPane.add(rdbtnMale);

        genderGroup = new ButtonGroup();
        genderGroup.add(rdbtnFemale);
        genderGroup.add(rdbtnMale);

        // --- Separator ---
        JSeparator sep = new JSeparator(JSeparator.VERTICAL);
        sep.setBounds(215, 10, 2, 270);
        contentPane.add(sep);

        // --- Polyclinics ---
        JLabel lblPolyclinic = new JLabel("Polyclinics");
        lblPolyclinic.setBounds(270, 15, 100, 16);
        contentPane.add(lblPolyclinic);

        JButton btnDermatology = new JButton("Dermatology");
        btnDermatology.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DepartmentPage page = new DepartmentPage(
                    "Dermatology",
                    DepartmentData.HOSPITALS,
                    DepartmentData.DERMATOLOGY_DOCTORS,
                    DepartmentData.DATES
                );
                page.setVisible(true);
            }
        });
        btnDermatology.setBounds(234, 42, 150, 22);
        contentPane.add(btnDermatology);

        JButton btnNeurology = new JButton("Neurology");
        btnNeurology.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DepartmentPage page = new DepartmentPage(
                    "Neurology",
                    DepartmentData.HOSPITALS,
                    DepartmentData.NEUROLOGY_DOCTORS,
                    DepartmentData.DATES
                );
                page.setVisible(true);
            }
        });
        btnNeurology.setBounds(234, 74, 150, 22);
        contentPane.add(btnNeurology);

        JButton btnCardiology = new JButton("Cardiology");
        btnCardiology.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DepartmentPage page = new DepartmentPage(
                    "Cardiology",
                    DepartmentData.HOSPITALS,
                    DepartmentData.CARDIOLOGY_DOCTORS,
                    DepartmentData.DATES
                );
                page.setVisible(true);
            }
        });
        btnCardiology.setBounds(234, 106, 150, 22);
        contentPane.add(btnCardiology);

        JButton btnEye = new JButton("Eye Clinic");
        btnEye.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DepartmentPage page = new DepartmentPage(
                    "Eye Clinic",
                    DepartmentData.HOSPITALS,
                    DepartmentData.EYE_CLINIC_DOCTORS,
                    DepartmentData.DATES
                );
                page.setVisible(true);
            }
        });
        btnEye.setBounds(234, 138, 150, 22);
        contentPane.add(btnEye);

        // --- Save Button ---
        JButton btnSave = new JButton("SAVE PATIENT");
        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                savePatient();
            }
        });
        btnSave.setBounds(50, 280, 130, 28);
        contentPane.add(btnSave);

        JButton btnViewAll = new JButton("View All");
        btnViewAll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AppointmentPage app = new AppointmentPage();
                app.setVisible(true);
            }
        });
        btnViewAll.setBounds(234, 200, 150, 22);
        contentPane.add(btnViewAll);
    }

    private void savePatient() {
        // ID kontrolü
        String idText = txtId.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(contentPane,
                "ID cannot be empty!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(contentPane,
                "ID must be a number!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ID kontrolü artık database'den
        if (DatabaseManager.idExistsInDB(id)) {
            JOptionPane.showMessageDialog(contentPane,
                "A patient with ID " + id + " already exists!",
                "Duplicate ID", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(contentPane,
                "Name cannot be empty!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String surname = txtSurname.getText().trim();
        if (surname.isEmpty()) {
            JOptionPane.showMessageDialog(contentPane,
                "Surname cannot be empty!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (genderGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(contentPane,
                "Please select a gender!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int age = (Integer) cbAge.getSelectedItem();
        String gender = genderGroup.getSelection().getActionCommand();

        Patient pat = new Patient(id, age, name, surname, gender);
        Patient.allPatients.add(pat);

        // Database'e kaydet
        DatabaseManager.savePatient(pat);

        JOptionPane.showMessageDialog(contentPane,
            "Patient saved!\nID: " + id + " | " + name + " " + surname);

        clearForm();
    }

    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtSurname.setText("");
        cbAge.setSelectedItem(30);
        genderGroup.clearSelection();
    }
}
