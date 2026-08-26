class Treatment {
    private int id;
    private String type;
    private String description;
    private double cost;

    public Treatment(int id, String type, String description, double cost) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.cost = cost;
    }

    public void applyTo(Patient patient) {
    	//ai added this idk why
    	patient.addTreatment(this);
        System.out.println("Applied " + type + " to " + patient.getName());
    }

    public double getCost() {
        return cost; 
    }
    public String getType() {
         return type; 
        }
}