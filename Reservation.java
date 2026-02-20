public class Reservation {

    private final String customerName;  // Rezervasyonu yapan kişinin adı
    private final String day;           // Rezervasyon yapılan gün (Monday, Tuesday ...)
    private final int hour;             // Saat (6,7,...12)
    private final boolean isSubscriber; // Abone mi, değil mi

    public Reservation(String customerName, String day, int hour, boolean isSubscriber) {
        this.customerName = customerName;
        this.day = day;
        this.hour = hour;
        this.isSubscriber = isSubscriber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDay() {
        return day;
    }

    public int getHour() {
        return hour;
    }

    public boolean isSubscriber() {
        return isSubscriber;
    }
}