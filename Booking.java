import java.util.Objects;
public final class Booking
 {
    private final String BookingId;
    private final String ResidentId;
    private final String VisitorId;
    private final String Section;
    private final Long timestamp;

    public Booking(String BookingId,String ResidentId,String VisitorId,String Section,Long timestamp){

        if (BookingId == null) {
        throw new IllegalArgumentException("bookingId cannot be null");
    }
        this.BookingId=BookingId;
        this.ResidentId=ResidentId;
        this.VisitorId=VisitorId;
        this.Section=Section;
        this.timestamp=timestamp;
    }

    @Override
    public int hashCode(){
        return Objects.hash(BookingId);
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof Booking)) return false;
        Booking booking = (Booking) o;
        return Objects.equals(BookingId,booking.BookingId);
    }

}
