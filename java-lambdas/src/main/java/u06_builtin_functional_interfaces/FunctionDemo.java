package u06_builtin_functional_interfaces;

import u00_model.Hotel;
import u00_model.HotelType;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

// Demonstrate Function<T, R>, andThen vs compose, identity, BiFunction, and Operator specializations.
public class FunctionDemo {
    public static void main(String[] args) {
        // 1. Basic Function<T, R>: maps input T to result R
        Function<String, Integer> stringLength = s -> s.length();
        System.out.println("Length of 'filter-kaapi': " + stringLength.apply("filter-kaapi"));

        Function<Hotel, Integer> getPrice = hotel -> hotel.getPricePerNight();
        Hotel hotel = new Hotel(5000, 3, HotelType.FOUR_STAR);
        System.out.println("Extracted hotel price: " + getPrice.apply(hotel));

        // 2. Chaining: andThen (left-to-right) vs compose (right-to-left)
        Function<Integer, Integer> addOne = x -> x + 1;
        Function<Integer, Integer> square = x -> x * x;

        // addOne.andThen(square) -> square(addOne(3)) = (3 + 1)^2 = 16
        int andThenResult = addOne.andThen(square).apply(3);
        // addOne.compose(square) -> addOne(square(3)) = (3^2) + 1 = 10
        int composeResult = addOne.compose(square).apply(3);

        System.out.println("\nandThen:  square(addOne(3)) = " + andThenResult);
        System.out.println("compose:  addOne(square(3)) = " + composeResult);

        // 3. Function.identity(): returns its input unchanged (useful in Streams/Collectors)
        Function<String, String> identity = Function.identity();
        System.out.println("\nFunction.identity().apply(\"kaapi\"): " + identity.apply("kaapi"));

        // 4. BiFunction<T, U, R>: maps two inputs to one output
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("\nBiFunction add(10, 20): " + add.apply(10, 20));

        // 5. Specializations when input and output types are identical
        // UnaryOperator<T> extends Function<T, T>
        UnaryOperator<Integer> doubleIt = x -> x * 2;
        // BinaryOperator<T> extends BiFunction<T, T, T>
        BinaryOperator<Integer> max = (a, b) -> a >= b ? a : b;

        System.out.println("UnaryOperator doubleIt(7): " + doubleIt.apply(7));
        System.out.println("BinaryOperator max(15, 25): " + max.apply(15, 25));
    }

    /*
     * Function<T, R> family:
     * - Function<T, R>: R apply(T t)
     *   - f.andThen(g)  runs f first, then passes the result to g -> g(f(x))
     *   - f.compose(g)  runs g first, then passes the result to f -> f(g(x))
     *   - Function.identity() returns a function that always returns its input argument
     * - BiFunction<T, U, R>: R apply(T t, U u)
     * - UnaryOperator<T>:  shorthand for Function<T, T>
     * - BinaryOperator<T>: shorthand for BiFunction<T, T, T>
     */
}