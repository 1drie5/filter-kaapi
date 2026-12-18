package u01_hardcoded_filtering;

import u00_model.Hotel;

import java.util.List;


public class HardcodedFilterDemo {
    public static void main(String[] args) {
        HotelService hotelService = new HotelService();

        List<Hotel> hotelsWithin5000 = hotelService.filterHotelsUpToPrice(5000);
        System.out.println("Hotels priced <= 5000:");
        for (Hotel hotel : hotelsWithin5000) {
            System.out.println(hotel);
        }
       
        List<Hotel> fiveStarHotels = hotelService.filterHotelsBy5Star();
        System.out.println("\n5-star hotels:");
        for (Hotel hotel : fiveStarHotels) {
            System.out.println(hotel);
        }
    }
}