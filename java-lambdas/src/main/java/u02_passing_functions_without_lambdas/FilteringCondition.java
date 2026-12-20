package u02_passing_functions_without_lambdas;

import u00_model.Hotel;

// Interface methods are implicitly public and abstract, so writing them is optional.
public interface FilteringCondition {
    boolean test(Hotel hotel);
}