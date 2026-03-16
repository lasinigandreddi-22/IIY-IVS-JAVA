import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {
        
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(3, "Mango");
        map.put(1, "Apple");
        map.put(2, "Banana");
        System.out.println("TreeMap: " + map);
        System.out.println("Value at key 2: " + map.get(2));    
        map.remove(1);
        for (Integer key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
    }
}