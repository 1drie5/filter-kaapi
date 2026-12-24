package u06_builtin_functional_interfaces;

import u00_model.Hotel;
import u00_model.HotelType;

import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;
import java.util.function.IntUnaryOperator;
import java.util.function.ToIntFunction;

// Demonstrate primitive functional interfaces that avoid autoboxing/unboxing overhead.
public class PrimitiveFunctionalInterfacesDemo {
    public static void main(String[] args) {
        // 1. IntPredicate: boolean test(int value) - avoids boxing int -> Integer
        IntPredicate isEven = n -> n % 2 == 0;
        System.out.println("IntPredicate isEven(8): " + isEven.test(8));

        // 2. IntConsumer: void accept(int value)
        IntConsumer printSquare = n -> System.out.println("IntConsumer: " + n + "^2 = " + (n * n));
        printSquare.accept(5);

        // 3. IntSupplier: int getAsInt()
        IntSupplier defaultStatusCode = () -> 200;
        System.out.println("IntSupplier status code: " + defaultStatusCode.getAsInt());

        // 4. IntFunction<R>: R apply(int value) - takes primitive int, returns reference type R
        IntFunction<String> formatPrice = price -> "Rs. " + price;
        System.out.println("IntFunction formatted price: " + formatPrice.apply(5000));

        // 5. ToIntFunction<T>: int applyAsInt(T value) - takes reference type T, returns primitive int
        ToIntFunction<Hotel> extractPrice = hotel -> hotel.getPricePerNight();
        Hotel hotel = new Hotel(10000, 4, HotelType.FOUR_STAR);
        System.out.println("ToIntFunction extracted price: " + extractPrice.applyAsInt(hotel));

        // 6. IntUnaryOperator: int applyAsInt(int operand) - int -> int with zero boxing
        IntUnaryOperator applyFlatDiscount = price -> price - 500;
        System.out.println("IntUnaryOperator discounted price: " + applyFlatDiscount.applyAsInt(5000));

        // 7. IntBinaryOperator: int applyAsInt(int left, int right) - (int, int) -> int
        IntBinaryOperator sum = (a, b) -> a + b;
        System.out.println("IntBinaryOperator sum(12, 18): " + sum.applyAsInt(12, 18));
    }

    /*
     * Why primitive functional interfaces exist:
     * - Java generics only accept reference types (e.g., Predicate<Integer>, Function<Integer, Integer>).
     * - Passing primitives to generic interfaces triggers autoboxing (int -> Integer) and unboxing
     *   (Integer -> int), which can introduce wrapper allocations and GC overhead in hot loops.
     * - java.util.function provides primitive variants for int, long, and double (plus BooleanSupplier):
     *   - IntPredicate / LongPredicate / DoublePredicate
     *   - IntConsumer  / LongConsumer  / DoubleConsumer
     *   - IntSupplier  / LongSupplier  / DoubleSupplier / BooleanSupplier
     *   - IntFunction<R>, ToIntFunction<T>, IntToDoubleFunction, IntUnaryOperator, IntBinaryOperator, etc.
     */
}