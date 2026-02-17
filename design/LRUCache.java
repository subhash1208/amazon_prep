import java.util.*;

public class LRUCache {
    class Node {
        int key, value;
        Node prev, next;
        
        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
    
    private HashMap<Integer, Node> cache;
    private int capacity;
    private Node head, tail;
    
    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();
        
        head = new Node(0, 0);
        tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        Node node = cache.get(key);
        if(node == null) return -1;
        
        moveToHead(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        Node node = cache.get(key);
        
        if(node == null) {
            Node newNode = new Node(key, value);
            
            if(cache.size() >= capacity) {
                Node tail = removeTail();
                cache.remove(tail.key);
            }
            
            cache.put(key, newNode);
            addNode(newNode);
        } else {
            node.value = value;
            moveToHead(node);
        }
    }
    
    private void addNode(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }
    
    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    
    private void moveToHead(Node node) {
        removeNode(node);
        addNode(node);
    }
    
    private Node removeTail() {
        Node lastNode = tail.prev;
        removeNode(lastNode);
        return lastNode;
    }
    
    public static void main(String[] args) {
        // Test the LRU Cache
        LRUCache lRUCache = new LRUCache(2);
        lRUCache.put(1, 1);
        lRUCache.put(2, 2);
        System.out.println(lRUCache.get(1)); // returns 1
        lRUCache.put(3, 3);                  // evicts key 2
        System.out.println(lRUCache.get(2)); // returns -1 (not found)
        lRUCache.put(4, 4);                  // evicts key 1
        System.out.println(lRUCache.get(1)); // returns -1 (not found)
        System.out.println(lRUCache.get(3)); // returns 3
        System.out.println(lRUCache.get(4)); // returns 4
    }
}