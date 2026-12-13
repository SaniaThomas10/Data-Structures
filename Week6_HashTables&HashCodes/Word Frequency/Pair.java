import java.util.Objects;

public class Pair<T, S> {

    T key;
    S value;

    public Pair(T key, S value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public int hashCode() {
        return key.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Pair<?, ?>))
            return false;

        Pair<?, ?> other = (Pair<?, ?>) obj;

        return Objects.equals(key, other.key);
    }

    @Override
    public String toString() {
        return key + ": " + value;
    }
}