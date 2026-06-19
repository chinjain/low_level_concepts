package cache.lru;//package cache.lru;

import java.util.HashMap;
import java.util.Map;

public class LRUCache<T> {

    private final int capacity;
    private Map<String, Node> map;
    private DoublyLinkedList queue;
    private int size;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.queue =  new DoublyLinkedList();
        this.size = 0;
    }


    public T get(final String key){

        Node node = map.get(key);
        if(node == null){
            return null;
        }
        queue.moveNodeToFront(node);
        return map.get(key).value;
    }

    public void put(final String key, final T value){
        Node current = map.get(key);
        if(current != null){
            current.value = value;
            queue.moveNodeToFront(current);
        }

        if(size == capacity){
            String rearKey = queue.getRearKey();
            queue.removeNodeFromRead();
            map.remove(rearKey);
            size--;
        }

        Node node = new Node(key, value);
        queue.addNodeToFront(node);
        map.put(key, node);
        size++;
    }

    private class Node{
        String key;
        T value;
        Node next, prev;

        public Node(String key, T value) {
            this.key = key;
            this.value = value;
            this.next = this.prev = null;
        }
    }

    private class DoublyLinkedList{
        private Node front,rear;

        public DoublyLinkedList(){
            front = rear = null;
        }

        public void moveNodeToFront(Node node){
            // access key will be in recently used move it to the front

            if(front == null){
                return;
            }

            if(node == rear){
                rear = rear.prev;
                rear.next = null;
            }else{
                node.prev.next = node.next;
                node.next.prev = node.prev;
            }

            node.prev = null;
            node.next = front;
            front.prev = node;
            front = node;
        }

        public void removeNodeFromRead(){
            if(rear == null){
                return;
            }

            if(front == rear){
                front = rear = null;
            }else{
                rear = rear.prev;
                rear.next = null;
            }

        }
        public String getRearKey(){
            return rear.key;
        }
        public void addNodeToFront(Node node){
            if(rear == null){
                front = rear = node;
                return;
            }
            node.next = front;
            front.prev = node;
            front = node;
        }

    }
}
