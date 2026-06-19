package custome_hash_map;

public class CustomHashMap {

    /*
        The Four Pillars of HashMap:
        1. The Bucket Array: An array of Node objects that acts as the primary storage.
        2. The Hash Function: A method to convert a Key into an array index.
        3. Collision Handling: What happens when two different keys point to the same index? (We use Separate Chaining via Linked Lists).
        4. Resizing (Rehashing): When the array gets too full (Load Factor), we double the size to keep operations at $O(1)$.
     */

    public static void main(String[] args) {
        System.out.println("Custom hash map starts");

        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("apple",100);
        map.put("kella", 200);

        System.out.println(map.get("apple"));
    }
}

class MyHashMap<K, V>{
    Node<K,V>[] buckets;
    private final int capacity = 16; // Initial capacity
    private int size = 0;

    public MyHashMap() {
        buckets = new Node[capacity];
    }

    private int getBucketIndex(K key){
        if(key == null) return 0;
        return Math.abs(key.hashCode()) % capacity;
    }

    public void put(K key, V value){
        int idx = getBucketIndex(key);
        Node<K, V> head = buckets[idx]; //O(1) time complexity we will get the entry node for the key from the array itself

        while (head != null){
            if(head.key.equals(key)){
                head.value = value;
                return;
            }
            head = head.next;
        }
        //Empty head condition or head is pointing to null after iteration.
        size++;
        Node<K, V> newNode = new Node<>(key, value);
        newNode.next = buckets[idx];
        buckets[idx] = newNode;
    }

    public V get(K key){
        int idx = getBucketIndex(key);
        Node<K, V> head = buckets[idx];

        while(head != null){
            if(head.key.equals(key)){
                return head.value;
            }
            head = head.next;
        }
        return null;
    }

    public boolean remove(K key){
        int idx = getBucketIndex(key);

        Node<K,V> head = buckets[idx];
        Node<K,V> previous = null;

        while (head != null){
            if(head.key.equals(key)){
                if(previous == null){
                    buckets[idx] = buckets[idx].next;
                    return true;
                }else{
                    previous.next = head.next;
                    return true;
                }
            }

            previous = head;
            head = head.next;
        }

        return false;
    }

    public void display(){
        for (int i = 0; i < capacity; i++){
            Node<K,V> entry = buckets[i];

            while(entry != null){
                System.out.println("{"+entry.key+"="+entry.value+"}" +" ");
                entry = entry.next;
            }
        }
    }

}

class Node<K,V>{
    final K key;
    V value;
    Node<K,V> next;

    public Node(K key, V value){
        this.key = key;
        this.value = value;
        this.next = null;
    }
}
