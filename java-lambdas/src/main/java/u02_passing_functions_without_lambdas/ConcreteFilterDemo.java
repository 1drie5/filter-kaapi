package u02_passing_functions_without_lambdas;

import u00_model.Hotel;

import java.util.List;

// Pass behavior into filterHotels(...) using concrete classes implementing FilteringCondition.
public class ConcreteFilterDemo {
    public static void main(String[] args) {
        HotelService hotelService = new HotelService();

        List<Hotel> hotelsUpTo2000 = hotelService.filterHotels(new FilterHotelsUpTo2000());
        System.out.println("Hotels priced <= 2000:");
        for (Hotel hotel : hotelsUpTo2000) {
            System.out.println(hotel);
        }

        List<Hotel> fiveStarHotels = hotelService.filterHotels(new FilterFiveStars());
        System.out.println("\n5-star hotels:");
        for (Hotel hotel : fiveStarHotels) {
            System.out.println(hotel);
        }
    }

    /*
     * Passing functions in Java (without lambdas):
     *
     * 1. Create an interface (with a single abstract method).
     * 2. Create a class that implements the interface.
     * 3. Implement the method with the logic (function body) you want to pass.
     * 4. Instantiate that class and pass the object as a parameter.
     */
}