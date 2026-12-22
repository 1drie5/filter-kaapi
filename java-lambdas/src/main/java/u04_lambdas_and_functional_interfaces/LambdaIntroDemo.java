package u04_lambdas_and_functional_interfaces;

import u00_model.Hotel;
import u00_model.HotelType;
import u02_passing_functions_without_lambdas.HotelService;

import java.util.List;

// Replace anonymous inner classes (u03) with lambda expressions and understand @FunctionalInterface.
public class LambdaIntroDemo {
    public static void main(String[] args) {
        HotelService hotelService = new HotelService();

        // Replaces the first anonymous inner class from u03 (full syntax before u05 shortcuts)
        List<Hotel> hotelsUpTo2000 = hotelService.filterHotels((Hotel hotel) -> {
            return hotel.getPricePerNight() <= 2000;
        });
        System.out.println("Hotels priced <= 2000:");
        for (Hotel hotel : hotelsUpTo2000) {
            System.out.println(hotel);
        }

        // Replaces the second anonymous inner class from u03
        List<Hotel> fiveStarHotels = hotelService.filterHotels((Hotel hotel) -> {
            return hotel.getHotelType() == HotelType.FIVE_STAR;
        });
        System.out.println("\n5-star hotels:");
        for (Hotel hotel : fiveStarHotels) {
            System.out.println(hotel);
        }
    }

    /*
     * Lambda syntax (3 parts):
     *   (parameters) -> { body }
     *
     * Functional Interface:
     * - An interface with exactly one abstract method (SAM).
     * - Any number of default and static methods are allowed.
     * - Redeclared public methods from java.lang.Object (like equals) do NOT count toward the limit.
     * - @FunctionalInterface is optional, but recommended so the compiler flags a second abstract method.
     * - With 2+ abstract methods, lambdas fail to compile because the interface is no longer a functional interface.
     *
     * Under the hood (correction from video description):
     * - The lecture compares lambdas to anonymous inner classes for intuition, but Java does NOT
     *   compile lambdas into anonymous inner classes; it uses invokedynamic at runtime instead.
     */
}