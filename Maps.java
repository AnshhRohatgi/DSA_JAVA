// import java.time.DayOfWeek;
import java.util.*;
public class Maps {
    public static void main(String[] args) {
        
        // * HashMap / LinkedHashMap ->
        Map<Integer, String> map2 = new HashMap<>();
        map2.put(107, "Rohatgi");
        map2.put(106, "Singh");
        map2.put(105, "Pal");
        
        
        // Map<Integer, String> map = new HashMap<>();
        // map.put(101, "Anshh");
        // map.put(102, "Vansh");
        // map.put(103, "Rohan");
        // System.out.println(map.put(103, "Abhay"));               // Rohan
        // System.out.println(map.putIfAbsent(104, "Vivek"));       // null - yes
        // map.putAll(map2);                                        // null - yes
        // System.out.println(map.size());                          // 3 -> 7
        // System.out.println(map.isEmpty());                       // false
        // System.out.println(map.get(101));                        // Anshh
        // System.out.println(map.getOrDefault(109, "Unknown"));    // Unknown
        // System.out.println(map.containsKey(104));                // true
        // System.out.println(map.containsValue("Anshh"));          // true
        // map2.clear();                                            // clear map2

        // java.util.Set<Integer> keyset = map.keySet(); 
        // System.out.println(keyset);                              // Set of keys in map
        // java.util.Collection<String> ValueSet = map.values();
        // System.out.println(ValueSet);                            // Set of Values in map

        // Set<Map.Entry<Integer, String>> entries = map.entrySet();
        // System.out.println(entries);                             // [101=Anshh, 102=Vansh, 103=Abhay, 104=Vivek]
        // System.out.println(map.entrySet());                      // [101=Anshh, 102=Vansh, 103=Abhay, 104=Vivek]
        // System.out.println(map);                                 // {101=Anshh, 102=Vansh, 103=Abhay, 104=Vivek}
        
        // map.remove(105);                                         // remove if key == 105
        // map.remove(106, "Singh");                                // remove if key == 106 && Value == Singh
        // map.replace(101, "AnshhRohatgi");                        // replace value where key == 101
        // map.replace(102, "Vansh", "VanshSingh");                 // replace value when key == 102 && OldValue == Vansh
        
        // Set<Map.Entry<Integer, String>> Entry = map.entrySet();
        // for(Map.Entry<Integer, String> entryloop : Entry){
        //     Integer keyloop = entryloop.getKey();
        //     String Valueloop = entryloop.getValue();

        //     System.out.println(keyloop+" - "+Valueloop);         // prints all Keys and Values
        // }
        
        // Map<Integer, String> map3 = Map.of(110, "Map3Name1", 111, "Map3Name2");
        // System.out.println(map3);


        // * TreeMap ->

        TreeMap<Integer, String> tree = new TreeMap<>();
        tree.put(101, "Anshh");
        tree.put(102, "Vansh");
        tree.put(103, "Rohan");
        System.out.println(tree.put(103, "Abhay"));                  // Rohan
        System.out.println(tree.putIfAbsent(104, "Vivek"));          // null - yes
        // System.out.println(tree.size());                          // 4
        // System.out.println(tree.isEmpty());                       // false
        // System.out.println(tree.get(101));                        // Anshh
        // System.out.println(tree.getOrDefault(109, "Unknown"));    // Unknown
        // System.out.println(tree.containsKey(104));                // true
        // System.out.println(tree.containsValue("Anshh"));          // true

        // java.util.Set<Integer> keyset = tree.keySet(); 
        // System.out.println(keyset);                              // Set of keys in map
        // java.util.Collection<String> valueSet = tree.values();
        // System.out.println(valueSet);                            // Set of Values in map

        // Set<Map.Entry<Integer, String>> entries = tree.entrySet();
        // System.out.println(entries);                             // Entries in sorted key order
        // System.out.println(tree.entrySet());                     // Entries in sorted key order
        // System.out.println(tree);                                // TreeMap contents in sorted key order
        
        // tree.remove(105);                                        // remove if key == 105
        // tree.remove(106, "Singh");                               // remove if key == 106 and value == Singh
        // tree.replace(101, "AnshhRohatgi");                       // replace value where key == 101
        // tree.replace(102, "Vansh", "VanshSingh");                // replace value when key == 102 and old value == Vansh
        
        // Set<Map.Entry<Integer, String>> Entry = tree.entrySet();
        // for(Map.Entry<Integer, String> entryloop : Entry){
        //     Integer keyloop = entryloop.getKey();
        //     String Valueloop = entryloop.getValue();

        //     System.out.println(keyloop+" - "+Valueloop);         // prints all Keys and Values
        // }
        
        // TreeMap<Integer, String> treemap3 = new TreeMap<>(Map.of(110, "Map3Name1", 111, "Map3Name2"));
        // System.out.println(treemap3);
        // System.out.println(tree.firstEntry());
        // System.out.println(tree.lastEntry());
        // System.out.println(tree.firstKey());
        // System.out.println(tree.lastKey());
        // System.out.println(tree.putFirst(101, "AnshhRohatgi"));
        // System.out.println(tree.putLast(110, "AnshhSingh"));
        // System.out.println(tree.descendingMap());
        // System.out.println(tree.descendingKeySet());
        // System.out.println(tree.higherKey(101));
        // System.out.println(tree.higherEntry(101));
        /*
        101=Anshh
        104=Vivek
        101
        104
        {104=Vivek, 103=Abhay, 102=Vansh, 101=Anshh}
        [104, 103, 102, 101]
        102
        102=Vansh 
        */

        
        //* Map<Integer, String> MoreMap1 = new Hashtable<>();
        /*
        - Thread-safe (synchronized).
        - Slower than HashMap because of synchronization overhead.
        - Does not allow null keys or values.
        - Does not guarantee insertion order.
        - Legacy class. 
        */

        // *Map<Integer, Integer> MoreMap2 = new WeakHashMap<>();
        /*
        - Keys are stored using weak references.
        - Entries can be automatically removed by the Garbage Collector when keys are no longer strongly referenced.
        - Allows one null key.
        - Does not guarantee insertion order.
        - Not thread-safe. 
        */

        // *Map<Integer, String> MoreMap3 = new IdentityHashMap<>();
        /*
        - Compares keys using == instead of equals().
        - Allows multiple keys that are equal according to equals() but are different objects.
        - Allows one null key.
        - Not thread-safe.
        - Does not guarantee insertion order.
        */

        // *Map<Integer, String> MoreMap4 = new Properties();
        /*
        - Extends Hashtable.
        - Thread-safe through inherited synchronization.
        - Designed to store configuration properties.
        - Traditionally stores String keys and String values.
        - Does not allow null keys or values.
        - Supports loading and saving .properties files. 
        
        *Properties p = new Properties();

        ^p.setProperty("username", "admin");
        ^p.setProperty("password", "12345");

        ^System.out.println(p.getProperty("username"));
        */

        // *Map<DayOfWeek, Integer> MoreMap5 = new EnumMap<>(DayOfWeek.class);
        /*
        - NO null key allowed,
        - Memory Efficint,
        - limited no. of entries,
        - preservse order of entry,
        - no hashcode 
        */

        // *Map<Integer, String> MoreMap6 = new ConcurrentHashMap<>();
        /*
        - Thread-safe.
        - Generally faster than Hashtable in concurrent applications.
        - Allows multiple threads to access and modify the map safely.
        - Does not allow null keys or values.
        - Does not guarantee insertion order.
        - Supports concurrent operations using internal concurrency mechanisms.
        */
        
        System.out.println("Anshh Rohatgi");                        // Anshh Rohatgi

    }
}
