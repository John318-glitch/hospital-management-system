class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String condition;
    private Doctor doctor;
    private Department department;
    private LinkedList<Treatment> treatments;
    private Room room;

    // Constructor: creates a patient
    public Patient(int id, String name, int age, String gender, String condition) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.condition = condition;
        this.treatments = new LinkedList<Treatment>();
    }

    public String getAgeGroup() {
        if (age < 13){
             return "Child";
        }else if (age < 20){
             return "Teen";
        }else if (age < 60){
         return "Adult";
        }else{
            return "Senior";
        }
    }

    public void addTreatment(Treatment treatment) {
        treatments.add(treatment);
    }

    public void requestDischarge() {
        System.out.println(name + " requests discharge.");
    }

    //getters,setters
    public String getName() {
         return name; 
         }
    public int getAge() {
         return age; 
         }
    public int getid() {
        return id; 
        }
    public String getCondition() {
         return condition; 
         }
  
    public LinkedList<Treatment> getTreatments() {
         return treatments; 
         }
    public void setDoctor(Doctor doctor) {
         this.doctor = doctor; 
         }
    public void setDepartment(Department department) {
         this.department = department; 
         }
    public void setRoom(Room room) {
         this.room = room; 
         }

    
    
    
	public Department getDepartment() {
		return department;
	}

	public void remove(Patient p) {
	    if (this == p) {
	        this.doctor = null;
	        this.department = null;
	        this.room = null;
	        this.treatments.delete();
	        this.condition = "";
	        this.name = "";
	        this.age = 0;
	        this.gender = "";

	        System.out.println("Patient data cleared successfully.");
	    } else {
	        System.out.println("Cannot remove: not the same patient object.");
	    }
	}



	
}