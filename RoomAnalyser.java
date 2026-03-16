package dsaproject;

public class RoomAnalyser {

    public static void showVacantBeds(Room[] rooms) {

        System.out.println("--- Room Vacancy Status ---");

        for (Room r : rooms) {

            int vacantBeds = r.totalBeds - r.occupiedBeds;

            System.out.println("Room " + r.roomNumber +
                    " || Total Beds: " + r.totalBeds +
                    " || Occupied: " + r.occupiedBeds +
                    " || Vacant Beds: " + vacantBeds);
        }
    }
}