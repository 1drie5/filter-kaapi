package u02_passing_functions_without_lambdas;

import u00_model.Hotel;

public class FilterHotelsUpTo2000 implements FilteringCondition {
    @Override
    public boolean test(Hotel hotel) {
        return hotel.getPricePerNight() <= 2000;
    }
}