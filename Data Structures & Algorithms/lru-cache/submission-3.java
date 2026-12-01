class LRUCache {

    private int cap;
    private HashMap<Integer, Node> map;
    private Node leastRecent;
    private Node mostRecent;

    public LRUCache(int capacity) { 
        this.cap = capacity;
        map = new HashMap<>();

        leastRecent = new Node(0,0);
        mostRecent = new Node(0,0);
        leastRecent.next = mostRecent;
        mostRecent.prev = leastRecent;
    }   
    // Remove on Left
    public void remove(Node node){
        Node prev = node.prev;
        Node next = node.next;

        prev.next = node.next;
        next.prev = node.prev;
        
    }
    // Insert On Right
    public void insert(Node node){
        Node prev = this.mostRecent.prev;
        prev.next = node;
        node.prev = prev;
        node.next = this.mostRecent;
        this.mostRecent.prev = node;
    }

    public int get(int key) {
        if(map.containsKey(key)){
            Node node = map.get(key);
            remove(node);
            insert(node);
            return node.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            remove(map.get(key));
        }
        map.put(key, new Node(key,value));
        insert(map.get(key));

        if(map.size() > cap){
            //Remove from list and delete the LRU in map
            Node lru = leastRecent.next;
            remove(lru);
            map.remove(lru.key);
        }
    }
}

public class Node{
    int key;
    int val;
    Node next;
    Node prev;

    Node(){};
    Node(int key, int value){
        this.key = key;
        this.val = value;
        this.prev = null;
        this.next = null;
    }

}
