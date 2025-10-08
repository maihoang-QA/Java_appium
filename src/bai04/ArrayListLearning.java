package bai04;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayListLearning {
    public static void main(String[] args) {
        //
        ArrayList<String> myStringList = new ArrayList<>();
        myStringList.add("2");
        Integer[] myNumbers = {1,2,3,4};
        List<Integer> myIntList = Arrays.asList(myNumbers);

        //ArrayList cho add giá trị trùng nhau
        myStringList.add("3");
        myStringList.add("3");

        for (String s : myStringList) {

        }

        //Truy xuất index để in các phần tử của list
        for (int elementIndex = 0; elementIndex < myStringList.size(); elementIndex++){
            System.out.println(myStringList.get(elementIndex));
        }

        myStringList.forEach(s ->{
            System.out.println(s);
        });

        //Removing duplicated element
        List<String> withoutDuplicatedStrList = new ArrayList<>();
for (int elementIndex = 0; elementIndex < myStringList.size();elementIndex++){
    if (!withoutDuplicatedStrList.contains(myStringList.get(elementIndex)))
    withoutDuplicatedStrList.add(myStringList.get(elementIndex));
        }

        System.out.println("=====After filtering======");
        for (String s : withoutDuplicatedStrList) {
            System.out.println(s);
        }

        //Update value |set
        myStringList.set(0,"1");
        myStringList.set(2,"4");
        myStringList.add(2,"3");
        myStringList.add("4");

        for (String s : myStringList) {
            System.out.println(s);
        }

        //Remove a value from array List | remove
        myStringList.remove("4");
        System.out.println("remove (Object o) ");
        for (String s : myStringList) {
            System.out.println(s);
        }

        //Declaration List<?> | add(Object 0), add(int index, Object 0)|Get|Update : set| remove

        //Sort
        List<String> messyStrList = Arrays.asList("A","C", "B");
        List<String> sortedList = messyStrList.stream().sorted().collect(Collectors.toList());

        System.out.println("====SORTED====");
        for (String s : sortedList) {
            System.out.println(s);
        }


    }
}
