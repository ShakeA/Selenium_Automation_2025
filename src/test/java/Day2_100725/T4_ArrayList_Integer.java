package Day2_100725;

import java.util.ArrayList;

public class T4_ArrayList_Integer {
    public static void main(String[] args) {

        //Create Integer areaCode ArrayList
        ArrayList<Integer> areaCode = new ArrayList<>();

        areaCode.add(713);
        areaCode.add(281);
        areaCode.add(832);
        areaCode.add(619);

        //Print out the first and third value from the areaCode list
        System.out.println("The first value is " + areaCode.get(0) + " and the third value is " + areaCode.get(3));

        areaCode.add(969);
        System.out.println("My new value is " + areaCode.get(4));


    }//end of main
}// end of class
