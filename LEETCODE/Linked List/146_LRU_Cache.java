class Node{
    int val;
    Node prev;
    Node next;

    public Node(int val){
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}

class LRUCache {
    int capacity;
    HashMap<Integer,Node> map;
    Node dhead;
    Node dtail;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        dhead = new Node(0);
        dtail = new Node(0);
        dhead.next = dtail;
        dtail.prev = dhead; 
    }

    public void remove(Node node){
        Node anode = node.next;
        Node bnode = node.prev;
        bnode.next = anode;
        anode.prev = bnode;
    }

    public void insert(Node node){
        node.next = dhead.next;
        node.prev = dhead;
        dhead.next.prev = node;
        dhead.next = node;  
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
            Node address = map.get(key);
            address.val = value;
            remove(address);
            insert(address);
        }
        else{
            if(map.size() == capacity){
                Node last = dtail.prev;
                remove(last);
                for(int x: map.keySet()){
                    if(map.get(x) == last){
                        map.remove(x);
                        break;
                    }
                }
            }
                Node node = new Node(value);
                map.put(key,node);
                insert(node);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */