// LC: LRU CACHE
// https://leetcode.com/problems/lru-cache/
import java.util.*;
public class LRUcache {
    class Node{
        int key;
        int val;
        Node next;
        Node prev;
        Node(int k, int v){
            key=k;
            val=v;
        }
    }
    Map<Integer,Node> m = new HashMap<>(); int capacity;
    Node head = new Node(-1, -1);
    Node tail = new Node(-1, -1);

    public LRUcache(int capacity) {
        m.clear();
        head.next= tail;
        tail.prev= head;
        this.capacity= capacity;
    }
    
    public int get(int key) {
        if(!m.containsKey(key)) return -1;
        Node n = m.get(key);
        deleteNode(n);
        insertAfterHead(n);
        return n.val;
    }
    
    public void put(int key, int value) {
        if(m.containsKey(key)){
            Node n = m.get(key);
            n.val = value;
            deleteNode(n);
            insertAfterHead(n);
        }else{
            if(m.size()==capacity){
                m.remove(tail.prev.key);
                deleteNode(tail.prev);
            }
                Node n = new Node(key, value);
                m.put(key, n);
                insertAfterHead(n);
            
        }
    }

    void deleteNode(Node n){
        n.next.prev = n.prev;
        n.prev.next = n.next;
    }
    void insertAfterHead(Node n){
        n.prev = head;
        n.next = head.next;
        n.next.prev = n;
        head.next =n;
    }
}
