package u01_hardcoded_filtering;

import u00_model.Hotel;
import u00_model.HotelType;

import java.util.ArrayList;
import java.util.List;

public class HotelService {
    private final List<Hotel> hotels = new ArrayList<>();

    public HotelService() {
        hotels.add(new Hotel(2000, 2, HotelType.THREE_STAR));
        hotels.add(new Hotel(1000, 1, HotelType.THREE_STAR));
        hotels.add(new Hotel(10000, 4, HotelType.FOUR_STAR));
        hotels.add(new Hotel(20000, 5, HotelType.FIVE_STAR));
        hotels.add(new Hotel(5000, 3, HotelType.FOUR_STAR));
    }

    private boolean isHotelUpToPrice(int price, Hotel hotel) {
        return hotel.getPricePerNight() <= price;
    }

    // Lecture names this filterHotelsLessThan while checking <= price
    public List<Hotel> filterHotelsUpToPrice(int price) {
        List<Hotel> filteredHotels = new ArrayList<>();

        for (Hotel hotel : hotels)
            if (isHotelUpToPrice(price, hotel))
                filteredHotels.add(hotel);

        return filteredHotels;
    }

    private boolean isHotel5Star(Hotel hotel) {
        return hotel.getHotelType() == HotelType.FIVE_STAR;
    }

    public List<Hotel> filterHotelsBy5Star() {
        List<Hotel> filteredHotels = new ArrayList<>();

        for (Hotel hotel : hotels)
            if (isHotel5Star(hotel))
                filteredHotels.add(hotel);

        return filteredHotels;
    }
}