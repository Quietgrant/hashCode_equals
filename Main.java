import java.util.HashSet;
import java.util.Set;

public class Main {
    
    public static void main(String[] args){

        Booking b1 = new Booking("B123","R34","V25","Nyati",1000L);
        Booking b2 = new Booking("B123","R34","V25","Nyati",1000L);
        Booking b3 = new Booking("B125","R35","V26","Mbogo",2000L);

        Set<Booking> sets = new HashSet<>();
        sets.add(b1);
        sets.add(b2);
        sets.add(b3);

        System.out.println(b1.equals(b2));
        System.out.println(b1.hashCode());
        System.out.println(b2.hashCode());
        System.out.println(b3.hashCode());

    }
}
