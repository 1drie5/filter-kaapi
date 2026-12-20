package u02_passing_functions_without_lambdas;

import u00_model.Hotel;
import u00_model.HotelType;

public class FilterFiveStars implements FilteringCondition {
    @Override
    public boolean test(Hotel hotel) {
        return hotel.getHotelType() == HotelType.FIVE_STAR;
    }
}