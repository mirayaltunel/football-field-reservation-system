import java.util.*;

public class ReservationSystem {
    private final String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    private final int[] hours = {6, 7, 8, 9, 10, 11, 12};

    // Her gün için saat -> Reservation nesnesi
    private final Map<String, Map<Integer, Reservation>>reservations;

    public ReservationSystem() {
        reservations = new HashMap<>();
        for (String day : days) {
            Map<Integer, Reservation> daySchedule = new HashMap<>();
            for (int hour : hours) {
                daySchedule.put(hour, null); 
            }
            reservations.put(day, daySchedule);
        }
    }
    // Rezervasyon ekleme
    public boolean bookReservation(Reservation reservation) {
        String day = reservation.getDay();
        int hour = reservation.getHour();
        Map<Integer, Reservation> daySchedule = reservations.get(day);

        if (daySchedule == null) {
            System.out.println("Geçersiz gün: " + day);
            return false;
        }

        Reservation existing = daySchedule.get(hour);

        if (existing == null) {
            daySchedule.put(hour, reservation);
            System.out.println("Rezervasyon başarılı: " + reservation.getCustomerName() 
                + " → " + day + " " + hour + "-" + (hour+1)
                + (reservation.isSubscriber() ? " (Subscriber)" : ""));
            return true;
        } else {
            // Saat dolu, başka kişi ekleyemez
            System.out.println("Saat dolu: " + day + " " + hour + "-" + (hour+1) 
                + " (Mevcut: " + existing.getCustomerName() + ")");
            return false;
        }
    }

    // Rezervasyonları yazdırma
    public void printSchedule() {
        for (String day : days) {
            System.out.println(day + ":");
            Map<Integer, Reservation> daySchedule = reservations.get(day);
            for (int hour : hours) {
                Reservation r = daySchedule.get(hour);
                if (r == null) {
                    System.out.println("  " + hour + "-" + (hour+1) + ": Available");
                } else {
                    System.out.println("  " + hour + "-" + (hour+1) + ": " 
                        + r.getCustomerName() 
                        + (r.isSubscriber() ? " (Subscriber)" : ""));
                }
            }
        }
    }

    // Haftalık reset (aboneler korunacak)
    public void resetWeek() {
        for (String day : days) {
            Map<Integer, Reservation> daySchedule = reservations.get(day);
            for (int hour : hours) {
                Reservation r = daySchedule.get(hour);
                // Abone değilse rezervasyonu temizle
                if (r != null && !r.isSubscriber()) {
                    daySchedule.put(hour, null);
                }
            }
        }
        System.out.println("Haftalık reset tamamlandı. Aboneler korunuyor.");
    }
}