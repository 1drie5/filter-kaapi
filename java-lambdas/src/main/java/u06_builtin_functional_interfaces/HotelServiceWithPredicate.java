package u06_builtin_functional_interfaces;

import u00_model.Hotel;
import u00_model.HotelType;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

// Replace custom FilteringCondition (u02) with Java's built-in Predicate<T>.
public class HotelServiceWithPredicate {
    private final List<Hotel> hotels = new ArrayList<>();

    public HotelServiceWithPredicate() {
        hotels.add(new Hotel(2000, 2, HotelType.THREE_STAR));
        hotels.add(new Hotel(1000, 1, HotelType.THREE_STAR));
        hotels.add(new Hotel(10000, 4, HotelType.FOUR_STAR));
        hotels.add(new Hotel(20000, 5, HotelType.FIVE_STAR));
        hotels.add(new Hotel(5000, 3, HotelType.FOUR_STAR));
    }

    // Separate class from u02's HotelService: overloading filterHotels(FilteringCondition)
    // and filterHotels(Predicate<Hotel>) in one class makes filterHotels(h -> ...) ambiguous.
    public List<Hotel> filterHotels(Predicate<Hotel> filterCondition) {
        List<Hotel> filteredHotels = new ArrayList<>();

        for (Hotel hotel : hotels) {
            if (filterCondition.test(hotel)) {
                filteredHotels.add(hotel);
            }
        }

        return filteredHotels;
    }
}