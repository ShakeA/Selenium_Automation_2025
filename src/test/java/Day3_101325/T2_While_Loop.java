package Day3_101325;

public class T2_While_Loop {
    public static void main(String[] args) {
        //create a linear Array of countries
        String[] countries = new String[]{"USA","Canada","Mexico","Bangladesh","China","India"};

        //Loop through the entire linear array and print out each of the values using while
        int i = 0;
        while(i < countries.length){
            System.out.println("Countries is " + countries[i]);

            i++; //which is same as i = i+1;
        }// end of loop

    }//end of main
}//end of class
