package cache.lru;

import java.util.List;
import java.util.Optional;

public interface Cache <K,V>{

    void put(K key, V value);
    Optional<V> get(K key);
    void delete(K key);
    int size();
    void clear();
    List<String> snapshot();

}
