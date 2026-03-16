import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {
   
        HashSet<String> set = new HashSet<>();

         set.add("Apple");
        set.add("Banana");
        set.add("Mango");
        set.add("Apple");   
        System.out.println("HashSet: " + set);
        System.out.println("Contains Banana? " + set.contains("Banana"));
        set.remove("Mango");
        for (String fruit : set) {
            System.out.println(fruit);
        }
    }
}