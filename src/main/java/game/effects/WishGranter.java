package game.effects;
import java.util.Map;
import java.util.Set;

@FunctionalInterface
public interface WishGranter {
    Map<Class<?>, Object> grant(Set<Class<?>> wishes);
}
