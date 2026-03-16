package dsaproject;

import java.util.*;

public class HostelHubMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array for rooms
        Room[] rooms = new Room[10];
        rooms[0] = new Room(101, 2);
        rooms[1] = new Room(102, 2);
        rooms[2] = new Room(103, 3);
        rooms[3] = new Room(104, 3);
        rooms[4] = new Room(105, 2);
        rooms[5] = new Room(106, 4);
        rooms[6] = new Room(107, 2);
        rooms[7] = new Room(108, 3);
        rooms[8] = new Room(109, 2);
        rooms[9] = new Room(110, 4);
        // HashMap for student -> room
        HashMap<Integer, Integer> studentRoom = new HashMap<>();

        // Queue for normal complaints
        Queue<Complaint> complaintQueue = new LinkedList<>();

        // Priority queue for emergency complaints
        PriorityQueue<Complaint> emergencyQueue =
                new PriorityQueue<>((a, b) -> b.priority - a.priority);

        // Stack for undo actions
        Stack<String> actionHistory = new Stack<>();

        int choice;

        do {
            System.out.println("\n---- HostelHub Menu ----");
            System.out.println("1 Add Student and Allot Room");
            System.out.println("2 View Student Room");
            System.out.println("3 Register Complaint");
            System.out.println("4 Solve Complaint");
            System.out.println("5 Register Emergency Complaint");
            System.out.println("6 Solve Emergency Complaint");
            System.out.println("7 Undo Last Action");
            System.out.println("8 View Room Vacancy");
            System.out.println("9 Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();

                    Student s = new Student(id, name, year);

                    boolean allotted = false;

                    for (Room r : rooms) {
                        if (r.hasVacancy()) {
                            r.allotBed();
                            studentRoom.put(id, r.roomNumber);
                            actionHistory.push("Allotted Room " + r.roomNumber + " to Student " + id);
                            System.out.println("Room allotted: " + r.roomNumber);
                            allotted = true;
                            break;
                        }
                    }

                    if (!allotted)
                        System.out.println("No rooms available");

                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();

                    if (studentRoom.containsKey(sid)) {
                        System.out.println("Room Number: " + studentRoom.get(sid));
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Complaint ID: ");
                    int cid = sc.nextInt();

                    System.out.print("Enter Issue: ");
                    String issue = sc.next();

                    complaintQueue.add(new Complaint(cid, issue, 1));

                    System.out.println("Complaint added to queue");
                    break;

                case 4:
                    if (!complaintQueue.isEmpty()) {
                        Complaint c = complaintQueue.poll();
                        System.out.println("Solved Complaint:");
                        c.display();
                    } else {
                        System.out.println("No complaints");
                    }
                    break;

                case 5:
                    System.out.print("Enter Complaint ID: ");
                    int ecid = sc.nextInt();

                    System.out.print("Enter Issue: ");
                    String eissue = sc.next();

                    System.out.print("Enter Priority (1-5): ");
                    int priority = sc.nextInt();

                    emergencyQueue.add(new Complaint(ecid, eissue, priority));

                    System.out.println("Emergency complaint added");
                    break;

                case 6:
                    if (!emergencyQueue.isEmpty()) {
                        Complaint ec = emergencyQueue.poll();
                        System.out.println("Solved Emergency Complaint:");
                        ec.display();
                    } else {
                        System.out.println("No emergency complaints");
                    }
                    break;

                case 7:
                    if (!actionHistory.isEmpty()) {
                        System.out.println("Undo Action: " + actionHistory.pop());
                    } else {
                        System.out.println("No actions to undo");
                    }
                    break;

                case 8:
                    RoomAnalyser.showVacantBeds(rooms);
                    break;

                case 9:
                    System.out.println("Exiting HostelHub...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 9);

        sc.close();
    }
}