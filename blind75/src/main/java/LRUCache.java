import org.w3c.dom.Node;

import java.util.HashMap;
import java.util.Map;

public class LRUCache<value> {

     class ListNode {
         int key;
         int value;
         ListNode next;
         ListNode prev;
         ListNode(int key, int value) {
             this.key = key;
             this.value = value;
         }
     }
     private ListNode head;
     private ListNode tail;
     private int size;
     private int capacity;
     public Map<Integer,ListNode> map;
     public LRUCache(int capacity) {
         capacity = capacity;
         head = new ListNode(-1, -1);
         tail = new ListNode(-1, -1);
         head.next = tail;
         tail.prev = head;
        map = new HashMap();
     }
     public ListNode get(int key) {
        if(!map.containsKey(key)) {
            return null;
        }
        ListNode node = map.get(key);
        remove(node);
        insert(node);
        return node;
     }
     public void put(int key, int value) {
        if(map.containsKey(key)) {

           ListNode node= map.get(key);

           remove(node);
           insert(node);

        }else{
            ListNode node = new ListNode(key, value);
            map.put(key, node);
            if (map.size() > capacity) {
                ListNode lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            insert(node);
        }

     }
    private void remove(ListNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    private void insert(ListNode node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
