package bai04;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapLearning {
    public static void main(String[] args) {
        Map<Integer, String> emergencyNumbers = new HashMap<>();
        emergencyNumbers.put(113, "Police"); //Đây là 1 entry
        emergencyNumbers.put(114, "Fire Dept");
        emergencyNumbers.put(115, "Hospital");
        //Overright giá trị cũ
        emergencyNumbers.put(115, "Hospital!");

        //Loop kiểu lấy theo key
       Set<Integer> allKeys =  emergencyNumbers.keySet();
        for (Integer key : allKeys) {
            System.out.println(emergencyNumbers.get(key));
        }
        //Replace
        emergencyNumbers.replace(113, "CSCD!");

        System.out.println("Removing=========\n");
//        for (Integer key : allKeys) {
//            if (emergencyNumbers.get(key).equals("Others"))
//                emergencyNumbers.remove(key);
//        }
        Iterator emergencyListIterator = emergencyNumbers.entrySet().iterator();
        while (emergencyListIterator.hasNext()){
            //emergencyListIterator.hasNext(): Đi từng entry 1 trong list
            Map.Entry<Integer, String> entry = (Map.Entry<Integer, String>) emergencyListIterator.next();
            String entryValue = entry.getValue();
           if (entryValue.equals("Others")){
               emergencyListIterator.remove();
               
           }
        }

        System.out.println("After removing...\n");
        for (Integer key : allKeys) {
            System.out.println(emergencyNumbers.get(key));

        }

        System.out.println("===================================\n");
        if (emergencyNumbers.containsKey(116)){
            emergencyNumbers.put(116,"Something!");
        }

        for (Integer key : allKeys) {
            System.out.println(emergencyNumbers.get(key));
        }

//        Iterator<Integer> keyIterator = allKeys.iterator();
//        while (keyIterator.hasNext()){
//            int currentKey =  keyIterator.next();
//            if (emergencyNumbers.get(currentKey).equals("Others"))
//                emergencyNumbers.remove(currentKey);
//        }
        }
    }

