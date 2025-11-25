package Day5_102025;

public class T3_Multiple_Conditions {
    public static void main(String[] args) {

        //declare 3 variables and assign values
        int a = 10;
        int b = 10;
        int c = 30;

        // using multiple conditions, verify is a+b is greater than c, less than c, or equal to c
        if( (a + b) > c ){
            System.out.println("a + b is greater than c");
        } else if ( (a + b) < c ){
            System.out.println("a + b is less than c");
        } else {
            System.out.println("a + b is equal to c");
        } // end of else




    }//end of main
}//end of class
