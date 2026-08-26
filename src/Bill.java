class Bill {
    private static int nextId = 1;
    private int id;
    private Patient patient;
    private double amount;
    private boolean isPaid;

    public Bill(Patient patient, double amount) {
        this.id = nextId++;
        this.patient = patient;
        this.amount = amount;
        this.isPaid = false;
    }

    public double calculateTotal() {
        return amount;
    }

    public void markPaid() {
        if(!isPaid) {
    	isPaid = true;
        
        System.out.println("Bill for" + patient.getid() );
        System.out.println("Bill #" + id + " marked as paid.");
        }
        }
}