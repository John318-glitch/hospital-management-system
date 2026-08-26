class Room {
	    private int number;
	    private String type;
	    private boolean isAvailable;
	    private boolean occupied;

	    public Room(int number, String type) {
	        this.number = number;
	        this.type = type;
	        this.isAvailable = true;
	        this.occupied = false;
	    }

	    public int getRoomNumber() {
	        return number;
	    }

	    public boolean isOccupied() { 
	        return occupied; 
	    }

	    public void setOccupied(boolean occ) {
	        occupied = occ;
	        isAvailable = !occ;
	    }

	    public void free() {
	        isAvailable = true;
	        occupied = false;
	        System.out.println("Room " + number + " is now free.");
	    }
	}