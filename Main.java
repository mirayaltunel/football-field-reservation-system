public class Main {
    public static void main(String[] args) {
        ReservationSystem system = new ReservationSystem();

        // Örnek rezervasyonlar
        system.bookReservation(new Reservation("Ali", "Monday", 6, false));
        system.bookReservation(new Reservation("Ayşe", "Monday", 7, true));  // Abone
        system.bookReservation(new Reservation("Mehmet", "Tuesday", 10, true)); // Abone
        system.bookReservation(new Reservation("Can", "Monday", 8, false));

        System.out.println("\n--- Haftanın Başlangıcı ---");
        system.printSchedule();

        // Haftalık reset
        system.resetWeek();

        System.out.println("\n--- Haftanın Sonu (Reset sonrası) ---");
        system.printSchedule();
    }
}