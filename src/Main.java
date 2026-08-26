
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // Setup initial hospital
        Hospital hospital = new Hospital("City Hospital", "123 Main St");

        boolean running = true;

        while (running) {
            System.out.println("\n===== Hospital Management Menu =====");
            System.out.println("1. Add Department");
            System.out.println("2. Add Doctor");
            System.out.println("3. Admit new patient");
            System.out.println("4. Assign doctor to patient");
            System.out.println("5. Prescribe treatment");
            System.out.println("6. Generate bill");
            System.out.println("7. Release patient");
            System.out.println("8. Add to ERQueue");
            System.out.println("9. remove to ERQueue");
            System.out.println("10. Show ER queue size");
            System.out.println("11. Save data to file");
            System.out.println("12. Load data from file");
            System.out.println("13. Exit");
            System.out.print("Choose an option: ");

            int choice = s.nextInt();
            s.nextLine(); // clear buffer

            switch (choice) {
                case 1: // Add Department
                    System.out.print("Enter department name: ");
                    String depName = s.nextLine();
                    System.out.print("Enter doctor ID: ");
                    int did = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter doctor name: ");
                    String dname = s.nextLine();
                    System.out.print("Enter specialty: ");
                    String specialty = s.nextLine();

                    System.out.print("Enter salary: ");
                    double salary = s.nextDouble();
                    s.nextLine();
                    Doctor headdoctor = new Doctor(did, dname, specialty, "head", salary);
                    Department dep = new Department(depName, headdoctor);
                    hospital.addDepartment(dep);
                    System.out.println("Department added: " + depName);
                    hospital.display_dep();
                    break;

                case 2: // Add Doctor
                    System.out.print("Enter doctor ID: ");
                    int ddid = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter doctor name: ");
                    String ddname = s.nextLine();
                    System.out.print("Enter specialty: ");
                    String dspecialty = s.nextLine();
                    System.out.print("Enter rank: ");
                    String drank = s.nextLine();
                    System.out.print("Enter salary: ");
                    double dsalary = s.nextDouble();
                    s.nextLine();

                    Doctor doctor = new Doctor(ddid, ddname, dspecialty, drank, dsalary);

                    LinkedList<Department> departments = hospital.getDepartments();
                    if (departments.getsize() == 0) {
                        System.out.println("No departments available. Add a department first.");
                        break;
                    }

                    System.out.println("Select department to assign doctor:");
                    for (int i = 0; i < departments.getsize(); i++) {
                        System.out.println((i + 1) + ". " + departments.get(i).getName());
                    }
                    int depChoice = s.nextInt() - 1;
                    s.nextLine();
                    if (depChoice < 0 || depChoice >= departments.getsize()) {
                        System.out.println("Invalid department choice.");
                        break;
                    }

                    Department selectedDep = departments.get(depChoice);
                    selectedDep.addDoctor(doctor);
                    System.out.println("Doctor " + ddname + " added to department " + selectedDep.getName());
                    break;

                case 3: // Admit Patient
                    System.out.print("Enter patient ID: ");
                    int pid = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter patient name: ");
                    String pname = s.nextLine();
                    System.out.print("Enter age: ");
                    int age = s.nextInt();
                    s.nextLine();
                    System.out.print("Enter gender: ");
                    String gender = s.nextLine();
                    System.out.print("Enter condition: ");
                    String condition = s.nextLine();

                    Patient patient = new Patient(pid, pname, age, gender, condition);

                    LinkedList<Department> deps = hospital.getDepartments();
                    if (deps.getsize() == 0) {
                        System.out.println("No departments available! Please add one first.");
                        break;
                    }

                    System.out.println("Select department for this patient:");
                    for (int i = 0; i < deps.getsize(); i++) {
                        System.out.println((i + 1) + ". " + deps.get(i).getName());
                    }

                    int depChoice2 = s.nextInt() - 1;
                    s.nextLine();

                    if (depChoice2 < 0 || depChoice2 >= deps.getsize()) {
                        System.out.println("Invalid department choice.");
                        break;
                    }

                
                    Department selectedDep1 = deps.get(depChoice2);
                    selectedDep1.assignPatient(patient);


                    hospital.admitPatient(patient);

                    
                    if (hospital.assignPatientToRoom(patient)) {
                        System.out.println("Patient " + patient.getName() + " assigned to a room successfully.");
                    } else {
                        System.out.println("No rooms available for patient " + patient.getName());
                    }

                    System.out.println("Patient admitted to: " + selectedDep1.getName());
                    break;

                case 4: // Assign doctor to patient
                    System.out.print("Enter patient name to assign doctor: ");
                    String assignName = s.nextLine();
                    LinkedList<Patient> plist = hospital.getPatients();
                    for (int i = 0; i < plist.getsize(); i++) {
                        Patient p = plist.get(i);
                        if (p.getName().equalsIgnoreCase(assignName)) {
                            hospital.assignDoctor(p);
                            break;
                        }
                    }
                    break;

                case 5: // Prescribe treatment
                    System.out.print("Enter patient name: ");
                    String tname = s.nextLine();
                    LinkedList<Patient> tlist = hospital.getPatients();
                    for (int i = 0; i < tlist.getsize(); i++) {
                        Patient p = tlist.get(i);
                        if (p.getName().equalsIgnoreCase(tname)) {
                            System.out.print("Enter treatment type: ");
                            String type = s.nextLine();
                            System.out.print("Enter description: ");
                            String desc = s.nextLine();
                            System.out.print("Enter cost: ");
                            double cost = s.nextDouble();
                            s.nextLine();
                            Treatment t = new Treatment(1, type, desc, cost);
                            p.addTreatment(t);
                            System.out.println("Treatment added.");
                        }
                    }
                    break;

                case 6: // Generate bill
                    System.out.print("Enter patient name for billing: ");
                    String bname = s.nextLine();
                    LinkedList<Patient> blist = hospital.getPatients();
                    for (int i = 0; i < blist.getsize(); i++) {
                        Patient p = blist.get(i);
                        if (p.getName().equalsIgnoreCase(bname)) {
                            Bill bill = hospital.generateBill(p);
                            System.out.print("Mark bill as paid? (y/n): ");
                            String paid = s.nextLine();
                            if (paid.equalsIgnoreCase("y"))
                                bill.markPaid();
                        }
                    }
                    break;

                case 7: // Release patient
                    System.out.print("Enter patient name to release: ");
                    String rname = s.nextLine();
                    LinkedList<Patient> rlist = hospital.getPatients();
                    Patient toRelease = null;
                    for (int i = 0; i < rlist.getsize(); i++) {
                        Patient p = rlist.get(i);
                        if (p.getName().equalsIgnoreCase(rname)) {
                            toRelease = p;
                            break;
                        }
                    }
                    if (toRelease != null)
                        hospital.releasePatient(toRelease);
                    else
                        System.out.println("Patient not found.");
                    break;
                case 8:
                	System.out.print("Enter patient ID: ");
                    int qpid = s.nextInt();
                    s.nextLine();

                    System.out.print("Enter patient name: ");
                    String qpname = s.nextLine();

                    System.out.print("Enter age: ");
                    int qage = s.nextInt();
                    s.nextLine();

                    System.out.print("Enter gender: ");
                    String qgender = s.nextLine();

                    System.out.print("Enter condition (critical/serious/moderate/minor): ");
                    String qcondition = s.nextLine();

                    Patient qp = new Patient(qpid, qpname, qage, qgender, qcondition);

                    // Add to ER Queue
                    hospital.getErQueue().addToQueue(qp);

                    System.out.println("Patient " + qp.getName() + " added to ER Priority Queue.");
                    break;
                    
                case 9:
                    
                    
                	   if (hospital.getErQueue().getQueueSize() == 0) {
                	        System.out.println("ER queue is empty. No patients to process.");
                	    } else {
                	        Patient next = hospital.getErQueue().nextPatient();
                	        System.out.println("Next patient to be treated:");
                	        System.out.println("ID: " + next.getid());
                	        System.out.println("Name: " + next.getName());
                	        System.out.println("Condition: " + next.getCondition());
                	        

                	    }
                	    break;
               
                  
                case 10:
                    System.out.println("ER queue size: " + hospital.getErQueue().getQueueSize());
                    break;

                case 11:
                    hospital.saveDataToFile();
                    break;

                case 12:
                    hospital.loadDataFromFile();
                    break;

                case 13:
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        s.close();
    }
}
