
public class ERQueue {
    private PriorityQueue<Patient> queue;

    // Constructor
    public ERQueue() {
        queue = new PriorityQueue<Patient>();
    }

    // Add a patient to the queue
    public void addToQueue(Patient p) {
        queue.enqueue(p, getSeverityLevel(p));
        System.out.println(p.getName() + " added to ER queue with severity " + p.getCondition());
    }
 

    public Patient nextPatient() {
        return queue.dequeue();
    }

    // Get current queue size
    public int getQueueSize() {
        return queue.size();
    }

    private int getSeverityLevel(Patient p) {
        switch (p.getCondition().toLowerCase()) {
            case "critical":
                return 4;
            case "serious":
                return 3;
            case "moderate":
                return 2;
            case "minor":
                return 1;
            default:
                return 0;
        }
    }


}
