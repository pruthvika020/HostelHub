package dsaproject;

public class Complaint {
    int id;
    String issue;
    int priority;

    public Complaint(int id, String issue, int priority) {
        this.id = id;
        this.issue = issue;
        this.priority = priority;
    }

    public void display() {
        System.out.println("Complaint ID: " + id + " Issue: " + issue + " Priority: " + priority);
    }
}
