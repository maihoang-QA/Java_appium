package bai11_2;

import java.util.*;

public class TestRacing {
    public static void main(String[] args) {
        Map<String, Integer> racingRecords = new HashMap<>();
        //mục đích cứ mỗi vòng đua ghi vào đây từng ng thắng cuộc
        //count xem sau 10 vòng đua thì tộc đó thắng bn lần
        //tộc nào thắng nhiều lần nhất thì giành chiến thắng
        //Tiger: chiến thắng 3 lần
        // Horse: chiến thắng 4 lần
        //Cat: chến thắng 3 lần
        int MAX_ROUND = 10;
        for (int roundNumber = 1; roundNumber <= MAX_ROUND; roundNumber++) {
            Horse horse = new Horse();
            Tiger tiger = new Tiger();
            List<Animal> animals = Arrays.asList(tiger,horse);

            Animal winner =  null;
            //Get the winner

            //Add into the racingRecords
            int currentWinRound = racingRecords.get(winner.name());
            racingRecords.replace(winner.name(), currentWinRound++);
        }
        
//        Animal finalWinnerFamilly = null;
        Map.Entry<String, Integer> finalWinnerFamilly = null;

        Iterator<Map.Entry<String, Integer>> racingRecordIterator = racingRecords.entrySet().iterator();
        while (racingRecordIterator.hasNext()) {
            Map.Entry<String, Integer> currentAnimalFamily = racingRecordIterator.next();
            if (finalWinnerFamilly == null) {
                finalWinnerFamilly = currentAnimalFamily;
            } else {
                Integer winTimes = currentAnimalFamily.getValue();
                if (winTimes > racingRecords.get(finalWinnerFamilly.getValue()))
                    finalWinnerFamilly = currentAnimalFamily;
            }
        }

        System.out.println(finalWinnerFamilly.getKey() + finalWinnerFamilly.getValue());

    }
}
