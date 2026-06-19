package cache.leastRecentUse;

public class LRUDemo{

    public static void main(String[] args) {
        LRUCache<String,Integer> cache = new LRUCache<>(2);

        cache.put("a",1);
        cache.put("b",2);

        System.out.println(cache.get("a"));

        cache.put("c",3);
        cache.put("c",3);
    }
}