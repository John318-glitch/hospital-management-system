   class Doctor extends Staff{
   
    private String specialization;
    private String rank;
    private Department department;
    private LinkedList<Patient> assignedPatients;

public Doctor(int id, String name, String specialization, String rank,double salary){
       super(id,name,specialization,salary);
        this.rank=rank;
        assignedPatients= new LinkedList<Patient>();
   }
//getters


	public String getSpecialization() { 
        return specialization; 
    }
    public String getRank() { 
        return rank; 
    }
    public Department getDepartment(){
     return department; 
     }
    public LinkedList<Patient> getAssignedPatients() {
         return assignedPatients;
     }
//setter
 public void setDepartment(Department department) {
        this.department = department;
    }


 public void addPatient(Patient patient) {
        assignedPatients.add(patient);
    }

    public void diagnose(Patient patient) {
        System.out.println(super.getName() + " diagnosing " + patient.getName());
    }

    public void prescribeTreatment(Patient patient, Treatment treatment) {
    	patient.addTreatment(treatment);
        System.out.println(super.getName() + " prescribed: " + treatment.getType() + " to " + patient.getName());
    }

    public void performSurgery(Patient patient) {
        System.out.println(super.getName() + " is performing surgery on " + patient.getName());
    }


    public boolean checkAgeGroup(Patient patient) {
        
        if( patient.getAge() < 18){
        return false;
        }
     return true;
        
    }


	



   }