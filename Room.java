package dsaproject;

public class Room {
    int roomNumber;
    int totalBeds;
    int occupiedBeds;

    public Room(int roomNumber, int totalBeds) {
        this.roomNumber = roomNumber;
        this.totalBeds = totalBeds;
        this.occupiedBeds = 0;
    }

    public boolean hasVacancy() {
        return occupiedBeds < totalBeds;
    }

    public void allotBed() {
        if (hasVacancy()) {
            occupiedBeds++;
        }
    }

    public void display() {
        System.out.println("Room " + roomNumber + " Beds: " + occupiedBeds + "/" + totalBeds);
    }
}