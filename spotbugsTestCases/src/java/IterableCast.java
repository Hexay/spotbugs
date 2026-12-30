import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class IterableCast {
    public static int toCollection(Iterable<String> iterable) {
        return ((Collection<String>) iterable).size();
    }

    public static int toList(Iterable<String> iterable) {
        return ((List<String>) iterable).size();
    }

    public static int toConcreteClass(Iterable<String> iterable) {
        return ((ArrayList<String>) iterable).size();
    }

    public static int checked(Iterable<String> iterable) {
        if (iterable instanceof Collection) {
            return ((Collection<String>) iterable).size();
        }
        return 0;
    }
}
