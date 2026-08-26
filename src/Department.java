
public class Department {
    private String name;
    private Doctor head;
    private LinkedList<Doctor> doctors;
    private LinkedList<Patient> patients;

    // constructor
    public Department(String name, Doctor head) {
        this.name = name;
        this.head = head;
        this.doctors = new LinkedList<Doctor>();
        this.patients = new LinkedList<Patient>();
        addDoctor(head);
    }

    // add doctor department
    public void addDoctor(Doctor d) {
        doctors.add(d);
        d.setDepartment(this);
    }

    // assign patient department
    public void assignPatient(Patient patient) {
        patients.add(patient);
        patient.setDepartment(this);
    }

    // remove patient department
    public void removePatient(Patient patient) {
        // remove the patient from the department's patient list
        patients.remove(patient);
    }

    // getters
    public String getName() {
        return name;
    }

    public LinkedList<Doctor> getDoctors() {
        return doctors;
    }

    // optional getter for patients
    public LinkedList<Patient> getPatients() {
        return patients;
    }
}
