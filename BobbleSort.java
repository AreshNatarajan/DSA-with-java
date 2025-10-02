import java.util.*;

public class BobbleSort {

    static ArrayList<Integer> list = new ArrayList<Integer>();

    // Function that adds 10 random numbers to the list 
    // ************************************************//

    static void addListToData() {
        Random randomNumber = new Random();
        for (int i = 0; i < 5; i++) {
            int random = randomNumber.nextInt(100); 
            list.add(random);
        }
    }

    // Bubble Sort function
    static void SortFunction() {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {  
            for (int j = 0; j < n - i - 1; j++) {  
                if (list.get(j) > list.get(j + 1)) {
                    // swap elements
                    //************//

                    int temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    public static void main(String[] aresh) {
        addListToData();

        System.out.println("Before sorting: " + list);

        SortFunction();

        System.out.println("After sorting: " + list);
    }
}
