package Day5_102025;

public class T4_Loop_Array_Conditions {
    public static void main(String[] args) {
        //create a linear Array of fruits
        String[] fruits = new String[]{"Apple","Banana","Orange","Pineapple","Grapes","Mango"};

        //Loop through the entire linear array but print out only when the fruit is grape or apple
        for(int i = 0; i < fruits.length; i++){
            if(fruits[i] == "Grapes"){
                System.out.println("Fruit is " + fruits[i]);
            }//end of if
             else if (fruits[i] == "Apple"){
                System.out.println("Fruit is " + fruits[i]);
            }//end of else if
        }// end of loop
    }//end of main
}//end of class
