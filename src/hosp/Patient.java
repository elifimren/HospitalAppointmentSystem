package hosp;

import java.util.ArrayList;

public class Patient {

    public static ArrayList<Patient> allPatients = new ArrayList<>();

    int id, age;
    String name, surname, gender;
    String hospital, doctor, date, department;

    public Patient(int id, int age, String name, String surname, String gender) {
        this.id = id;
        this.age = age;
        this.name = name;
        this.surname = surname;
        this.gender = gender;
    }

    public void setAppointment(String hospital, String doctor, String date, String department) {
        this.hospital = hospital;
        this.doctor = doctor;
        this.date = date;
        this.department = department;
    }

    public boolean hasAppointment() {
        return hospital != null && doctor != null && date != null;
    }

    public static boolean idExists(int id) {
        for (Patient p : allPatients) {
            if (p.id == id) return true;
        }
        return false;
    }
}
