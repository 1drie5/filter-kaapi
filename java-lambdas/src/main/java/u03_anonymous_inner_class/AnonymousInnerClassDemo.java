package u03_anonymous_inner_class;

import u00_model.Hotel;
import u00_model.HotelType;
import u02_passing_functions_without_lambdas.FilteringCondition;
import u02_passing_functions_without_lambdas.HotelService;

import java.util.List;

// Replace separate concrete filter classes (u02) with inline anonymous inner classes.
public class AnonymousInnerClassDemo {
    public static void main(String[] args) {
        HotelService hotelService = new HotelService();

        // Replaces FilterHotelsUpTo2000 from u02
        List<Hotel> hotelsUpTo2000 = hotelService.filterHotels(new FilteringCondition() {
            @Override
            public boolean test(Hotel hotel) {
                return hotel.getPricePerNight() <= 2000;
            }
        });
        System.out.println("Hotels priced <= 2000:");
        for (Hotel hotel : hotelsUpTo2000) {
            System.out.println(hotel);
        }

        // Replaces FilterFiveStars from u02
        List<Hotel> fiveStarHotels = hotelService.filterHotels(new FilteringCondition() {
            @Override
            public boolean test(Hotel hotel) {
                return hotel.getHotelType() == HotelType.FIVE_STAR;
            }
        });
        System.out.println("\n5-star hotels:");
        for (Hotel hotel : fiveStarHotels) {
            System.out.println(hotel);
        }
    }

    /*
     * Anonymous Inner Class:
     *
     * - Creates an unnamed class implementing FilteringCondition and instantiates it inline.
     * - Avoids writing separate named classes (FilterHotelsUpTo2000, FilterFiveStars).
     * - The compiler still generates .class files for anonymous classes.
     */
}