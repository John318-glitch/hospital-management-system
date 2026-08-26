class Staff {
    private int id;
    private String name;
    private String role;
    private double salary;

    public Staff(int id, String name, String role, double salary) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    public String getName() {
         return name; 
         }
    public String getRole() {
         return role; 
         }
}