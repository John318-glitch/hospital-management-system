
import java.util.*;
import java.io.*;

class Hospital {
    private String name;
    private String address;
    private LinkedList<Department> departments;
    private LinkedList<Patient> patients;
    private LinkedList<Staff> staff;
    private ERQueue erQueue;
    private Room[] Room;
    int roomNb;
    // Constructor
    public Hospital(String name, String address) {
        this.name = name;
        this.address = address;
        this.departments = new LinkedList<>();
        this.patients = new LinkedList<>();
        this.staff = new LinkedList<>();
        this.erQueue = new ERQueue();
        Room = new Room[500];
        int roomNb;
        for (int i = 0; i < 500; i++) {
            Room[i] = new Room(i + 1, "avalable");
        }
    }
    public boolean assignPatientToRoom(Patient p) {
        for (int i = 0; i < Room.length; i++) {
            if (!Room[i].isOccupied()) {  // found empty room
                Room[i].setOccupied(true);
                System.out.println("Assigned patient " + p.getName() + " to room " + Room[i].getRoomNumber());
                return true;
            }
        }
        System.out.println("No available rooms. Hospital is full.");
        return false;
    }
    // Add department
    public void addDepartment(Department department) {
        departments.add_back(department);
    }

    public void display_dep() {
        Node<Department> sm = departments.first;
        int i = 1;
        while (sm != null) {
            // print department name (use getName())
            System.out.println(i + ". " + sm.data.getName());
            sm = sm.next;
            i++;
        }
    }

    // Admit patient
    public void admitPatient(Patient p) {
        patients.add(p);

        Doctor d = assignDoctor(p);

        if (d != null)
            System.out.println("Patient " + p.getName() + " assigned to doctor " + d.getName());
        else
            System.out.println("No doctor available for patient " + p.getName());
    }

    // Collect all doctors in hospital
    public LinkedList<Doctor> getAvailableDoctors() {
        LinkedList<Doctor> list = new LinkedList<>();

        for (int i = 0; i < departments.getsize(); i++) {
            Department dep = departments.get(i);

            LinkedList<Doctor> docs = dep.getDoctors();

            for (int j = 0; j < docs.getsize(); j++) {
                list.add(docs.get(j));
            }
        }

        return list;
    }

    // Assign doctor
    public Doctor assignDoctor(Patient patient) {
        LinkedList<Doctor> doctors = getAvailableDoctors();

        Doctor best = null;
        int minPatients = Integer.MAX_VALUE;

        for (int i = 0; i < doctors.getsize(); i++) {
            Doctor d = doctors.get(i);

            int size = d.getAssignedPatients().getsize();

            if (size < minPatients) {
                minPatients = size;
                best = d;
            }
        }

        if (best != null)
            best.addPatient(patient);

        return best;
    }

    // Transfer patient
    public void transferPatient(Patient patient, Department department) {
        if (patient.getDepartment() != null)
            patient.getDepartment().removePatient(patient);

        department.assignPatient(patient);
        patient.setDepartment(department);

        System.out.println("Transferred " + patient.getName() + " to " + department.getName());
    }

    // Release patient
    public void releasePatient(Patient patient) {
        patients.remove(patient);

        if (patient.getDepartment() != null)
            patient.getDepartment().removePatient(patient);

        System.out.println("Patient " + patient.getName() + " released.");
    }

    // Generate bill
    public Bill generateBill(Patient patient) {
        double total = 0;

        LinkedList<Treatment> treatments = patient.getTreatments();

        for (int i = 0; i < treatments.getsize(); i++) {
            Treatment t = treatments.get(i);
            total += t.getCost();
        }

        Bill bill = new Bill(patient, total);

        System.out.println("Bill generated for " + patient.getName() + ": $" + total);

        return bill;
    }

    // Save data (fixed loops)
    public void saveDataToFile() {
        String file = "C:\\Users\\user\\Desktop\\Hospital.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {

            writer.write("Hospital: " + name + " | Address: " + address + "\n\n");

            writer.write("Departments:\n");
            for (int i = 0; i < departments.getsize(); i++) {
                Department d = departments.get(i);
                writer.write(" - " + d.getName() + " (Doctors: " + d.getDoctors().getsize() + ")\n");
            }

            writer.write("\nPatients:\n");
            for (int i = 0; i < patients.getsize(); i++) {
                Patient p = patients.get(i);
                writer.write(" - " + p.getName() + " | Age: " + p.getAge() +
                        " | Condition: " + p.getCondition() + "\n");
            }

            writer.write("\nStaff:\n");
            for (int i = 0; i < staff.getsize(); i++) {
                Staff s = staff.get(i);
                writer.write(" - " + s.getName() + " (" + s.getRole() + ")\n");
            }

            writer.write("\nER Queue size: " + erQueue.getQueueSize() + "\n");

            System.out.println("Data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    // Load file
    public void loadDataFromFile() {
        String file = "C:\\Users\\user\\Desktop\\Hospital.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = reader.readLine()) != null)
                System.out.println(line);

            System.out.println("File loaded.");

        } catch (IOException e) {
            System.out.println("Error loading: " + e.getMessage());
        }
    }

    // Getters
    public ERQueue getErQueue() {
        return erQueue;
    }

    public LinkedList<Patient> getPatients() {
        return patients;
    }

    public LinkedList<Department> getDepartments() {
        return departments;
    }
}
