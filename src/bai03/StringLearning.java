package bai03;

public class StringLearning {
    public static void main(String[] args) {
        //String declaration and compare 2 Strings

        //Tạo ra cùng 1 đối tượng trong String pool
        String s1 = "Cat";
        String s2 = "Cat";

        //Tạo ra 1 đối tươnng vùng nhớ mới ở String heap
        String s3 = new String("Cat");

        System.out.println(s1==s2);//true
        System.out.println(s1==s3);//false


        //Check lower, uppercase, digit....
        String myPasswordStr = "123myPassword";
        char[] myCharacters = myPasswordStr.toCharArray();
        int totalDigits = 0;
        int totalUpperCases = 0;
        int totallowerCases = 0;

        for (char character : myCharacters) {
            if (Character.isDigit(character))
                totalDigits++;
            if (Character.isUpperCase(character))
                totalUpperCases++;
            if (Character.isLowerCase(character))
                totallowerCases++;
        }
        if (totalDigits ==0 || totallowerCases==0||totalUpperCases==0){
            System.out.println("Incorrect password");
        }else{
            System.out.println("You are all set!");
        }

        //Replacement
        String badwordContainer = "bad, very bad, sth else, bad";
        String filteredStr = badwordContainer.replace("bad","***");
        System.out.println(filteredStr);

        //Trim

        //Substring, indexOf,..., split
        String url = "https://www.google.com.vn/";

        //existence of Character
        url.indexOf("x");
        url.indexOf("m");

        //Sub-str
        String domainName = url.substring(8,url.length());
        System.out.println(domainName);

        //Split
        String[] splitString  = url.split("");
        for (String s : splitString) {
            System.out.println(s);

            //simple Regex | Regular Expression
            String myCookTimes = " 105 mins    ";
            //Tat ca [] nhung cai j khong thuoc (^) (0-9)
            String myCookTimeStr = myCookTimes.replaceAll("[^0-9]","");
            int myCookTimeInt =  Integer.parseInt(myCookTimeStr);
            System.out.println("Cook time: " +myCookTimeInt);

            //Concat | StringBuilder
            String prefx = "Hello";
            String postfix = "World!!";
            String completeGreetingStr = prefx.concat(postfix).concat("!"); //Nối chuỗi
            System.out.println(completeGreetingStr);

        }

    }



}
