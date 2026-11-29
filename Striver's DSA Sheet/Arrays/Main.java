import java.util.*;
import java.io.*;

class Fundamentals {
    static void LinearSearch(Scanner sc) {
        ArrayList<Integer> arr = new ArrayList<>();
        int n;
        System.out.println("Provide the Length of Array: ");
        n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }
        int t;
        System.out.println("Provide the Item to Find in the Array: ");
        t = sc.nextInt();
        // if (arr.contains(t)) {
        //     System.out.println("Item is inside the Array");
        // } else {
        //     System.out.println("The Item was Not Found in the Array");
        // }
        // is not always reliable
        for(int i=0;i<n;i++){
            if(arr.get(i).equals(t)){
                System.out.println("The Value exists at "+ i + " Index");
                return;
            }
        }
        System.out.println("The Value Was not found in the Array");
        return;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Executing Fundamentals:");
        Fundamentals.LinearSearch(sc);
        sc.close();
    }
}