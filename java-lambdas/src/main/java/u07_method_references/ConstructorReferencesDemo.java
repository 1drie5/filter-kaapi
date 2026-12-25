package u07_method_references;

import u00_model.Hotel;
import u00_model.HotelType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;

// Demonstrate constructor references (ClassName::new) and array constructor references (Type[]::new).
public class ConstructorReferencesDemo {
    public static void main(String[] args) {
        // 1. Standard library no-arg constructor: () -> new ArrayList<>()
        Supplier<List<String>> listFactory = ArrayList::new;
        List<String> firstList = listFactory.get();
        List<String> secondList = listFactory.get();
        firstList.add("u07");
        System.out.println("ArrayList::new -> first=" + firstList + ", second=" + secondList
                + ", distinct=" + (firstList != secondList));

        // 2. Overloaded constructors: target functional interface decides which constructor is bound
        // 0-arg: () -> new RoomBooking()
        Supplier<RoomBooking> defaultBooking = RoomBooking::new;
        // 1-arg: guest -> new RoomBooking(guest)
        Function<String, RoomBooking> singleNightBooking = RoomBooking::new;
        // 2-arg: (guest, nights) -> new RoomBooking(guest, nights)
        BiFunction<String, Integer, RoomBooking> customBooking = RoomBooking::new;

        System.out.println("\nOverloaded constructor selection with RoomBooking::new:");
        System.out.println("  Supplier   -> " + defaultBooking.get());
        System.out.println("  Function   -> " + singleNightBooking.apply("Aarav"));
        System.out.println("  BiFunction -> " + customBooking.apply("Meera", 3));

        // 3. 3-arg constructor using a custom @FunctionalInterface:
        // (price, rating, type) -> new Hotel(price, rating, type)
        HotelFactory hotelFactory = Hotel::new;
        Hotel createdHotel = hotelFactory.create(8000, 4, HotelType.FOUR_STAR);
        System.out.println("\nCustom 3-arg Hotel::new -> " + createdHotel);

        // 4. Array constructor reference: size -> new String[size]
        // Commonly used with Streams, e.g., stream.toArray(String[]::new)
        IntFunction<String[]> stringArrayFactory = String[]::new;
        String[] slots = stringArrayFactory.apply(3);
        slots[0] = "Morning";
        slots[1] = "Afternoon";
        slots[2] = "Evening";
        System.out.println("\nArray constructor String[]::new -> " + Arrays.toString(slots));
    }

    @FunctionalInterface
    private interface HotelFactory {
        Hotel create(int pricePerNight, int rating, HotelType hotelType);
    }

    private static class RoomBooking {
        private final String guestName;
        private final int nights;

        RoomBooking() {
            this("Walk-in Guest", 1);
        }

        RoomBooking(String guestName) {
            this(guestName, 1);
        }

        RoomBooking(String guestName, int nights) {
            this.guestName = guestName;
            this.nights = nights;
        }

        @Override
        public String toString() {
            return "RoomBooking [guestName=" + guestName + ", nights=" + nights + "]";
        }
    }

    /*
     * Constructor References (ClassName::new):
     * - Lazy: writing RoomBooking::new does NOT instantiate an object immediately;
     *   construction happens only when get() / apply(...) / create(...) is invoked.
     * - Overloading: the compiler matches the constructor signature to the target
     *   functional interface's abstract method parameters.
     * - For 3+ constructor arguments, define a small custom @FunctionalInterface (like HotelFactory).
     */
}