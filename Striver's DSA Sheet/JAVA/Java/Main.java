package Java;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.*;

// NOTES
// FUNDAMENTALS
// ARRAYLIST - is different from ARRAYS -
// LINEAR SEARCH NOTES : INSTEAD OF .contains() ARRAYLIST uses .get(index) method and then .equals(t) - where t is the element to compare
// LARGEST ELEMENT NOTES : FOR SORTING ARRAYLIST USES COMPARATOR THEN NATURAL ORDER OR REVERSE ORDER then u can use .get(index) to display the value at that index
// SECOND LARGEST ELEMENT : FOR SECOND LARGEST ELEMENT IN THE ARRAY - WE USE arr = arr.stream().distinct().collect(Collectors.toCollection(ArrayList::new)); THEN SORT IN DESCENDING ORDER
// MAX CONSEQUTIVE ONES : Create new array and keep appending and storing their frequency of ones in the new array - then reverse sort and provide the max frequency
// LEFT ROTATE BY ONE : Create 2 arrays - and then arrTemp.add(arr.get(i)) where i starts from 0 then manually push arrTemp.add(arr.get(0)) - th first index goes to the last of arrTemp hence rotating
// LEFT ROTATE BY K : Create 2 arrays - and then use arrTemp.add(arr.get(i)) where i starts from k - the places needs to be rotated - then another for loop sstarts from i=0 to i<k for filling the places after rotating at the end of tha array
// LOGICBUILDING
// MOVE ZEROES TO END : Keep Counter and loop thru the array as soon as u get 0 increment the counter if not zero then add the elements in the new array list - at the end add zeroes counter number of times.
// REMOVE DUPLICATES : use arraylist and then arr = arr.stream().distinct().collect(Collectors.toCollection(ArrayList::new)); function to remove the duplicates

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
    static void LargestElement(Scanner sc){
        ArrayList<Integer> arr = new ArrayList<>();
        int n;
        System.out.println("PRovide the Length of the Array");
        n = sc.nextInt();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        arr.sort(Comparator.reverseOrder());
        System.out.println("The Largest ELement is "+ arr.get(0));
    }
    static void SecondLargestElement(Scanner sc){
        ArrayList<Integer> arr = new ArrayList<>();
        int n;
        System.out.println("Provide the Size of the Array : ");
        n = sc.nextInt();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        // Remove Duplicates if possible
        arr = arr.stream().distinct().collect(Collectors.toCollection(ArrayList::new));
        arr.sort(Comparator.reverseOrder());
        System.out.println("The Second Largest Element is "+arr.get(1));
    }
    static void MaxConsequtiveOnes(Scanner sc){
        ArrayList<Integer> arr = new ArrayList<>();
        int n;
        n=sc.nextInt();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        int freq = 0;
        ArrayList<Integer> count = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(arr.get(i).equals(1)){
                freq++;
            }
            else{
                freq=0;
            }
            count.add(freq);
        }
        count.sort(Comparator.reverseOrder());
        System.out.println("The Maximum Consequtive Ones are "+count.get(0));
    }
    static void LeftRotateArrayByOne(Scanner sc){
        ArrayList<Integer> arr = new ArrayList<>();
        int n;
        System.out.println("Provide the Size off the arrAY: ");
        n=sc.nextInt();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        ArrayList<Integer> arrTemp = new ArrayList<>();
        for(int i=1;i<n;i++){
            arrTemp.add(arr.get(i));
        }
        arrTemp.add(arr.get(0));
        System.out.println("The Left Rotate Array is "+arrTemp);
    }
    static void LeftRotateArrayByKPlaces(Scanner sc){
        ArrayList<Integer> arr = new ArrayList<>();
        int n;
        System.out.println("SIze of Array: ");
        n = sc.nextInt();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        ArrayList<Integer> arrTemp = new ArrayList<>();
        int k;
        System.out.println("Enter the PLaces to ROTAte : ");
        k=sc.nextInt();
        for(int i=k;i<n;i++){
            arrTemp.add(arr.get(i));
        }
        for(int i=0;i<k;i++){
            arrTemp.add(arr.get(i));
        }
        System.out.println("The Array Rotated "+ k +" places is : "+arrTemp);
    }
}

class LogicBuilding {
    static void MoveZeroesToTheEnd(Scanner sc){
        ArrayList<Integer> arr = new ArrayList<>();
        int n;
        System.out.println("Provide the Length of the Array : ");
        n=sc.nextInt();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        ArrayList<Integer> arrTemp = new ArrayList<>();
        int count = 0;
        for(int i=0;i<n;i++){
            if(arr.get(i).equals(0)){
                count++;
            }
            else{
                arrTemp.add(arr.get(i));
            }
        }
        for(int i=0;i<count;i++){
            arrTemp.add(0);
        }
        System.out.println("The New Array is : "+arrTemp);
    }
    static void RemoveDuplicates(Scanner sc){
        ArrayList<Integer> arr = new ArrayList<>();
        int n;
        System.out.println("PRovide the SIze of the array: ");
        n = sc.nextInt();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        arr = arr.stream().distinct().collect(Collectors.toCollection(ArrayList::new));
        System.out.println("the New Array is "+arr);
    }
    static void MissingNumber(Scanner sc){
        int n;
        n=sc.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        for(int i=0;i<n;i++){
            if(arr.get(i).equals(i)){
            }
            else{
                System.out.println("The Missing Number is "+i);
            }
        }
    }
    static void UnionOfTwoSortedArrays(Scanner sc){
        int a,b;
        a = sc.nextInt();
        b = sc.nextInt();
        ArrayList<Integer> arrOne = new ArrayList<>();
        ArrayList<Integer> arrTwo = new ArrayList<>();
        // Array assume to be sorted
        for(int i=0;i<a;i++){
            arrOne.add(sc.nextInt());
        }
        for(int i=0;i<b;i++){
            arrTwo.add(sc.nextInt());
        }
        int c = a+b;
        arrOne.add(arrTwo);
        ArrayList<Integer> arrThree = new ArrayList<>();
        arrThree = arrOne.sort(Comparator.naturalOrder());
    }
    static void IntersectionOfTwoSortedArrays(Scanner sc){
        int a,b;
        a=sc.nextInt();
        b=sc.nextInt();
        ArrayList<Integer> arrOne = new ArrayList<>();
        ArrayList<Integer> arrTwo = new ArrayList<>();
        // Array Assume to be sorted
        for(int i=0;i<a;i++){
            arrOne.add(sc.nextInt());
        }
        for(int i=0;i<b;i++){
            arrTwo.add(sc.nextInt());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Executing Fundamentals:");
        // Fundamentals.LinearSearch(sc);
        // Fundamentals.LargestElement(sc);
        // Fundamentals.SecondLargestElement(sc);
        // Fundamentals.MaxConsequtiveOnes(sc);
        // Fundamentals.LeftRotateArrayByOne(sc);
        // Fundamentals.LeftRotateArrayByKPlaces(sc);
        // LogicBuilding.MoveZeroesToTheEnd(sc);
        // LogicBuilding.RemoveDuplicates(sc);
        // LogicBuilding.MissingNumber(sc);
        // LogicBuilding.UnionOfTwoSortedArrays(sc);
        // LogicBuilding.IntersectionOfTwoSortedArrays(sc);
        sc.close();
    }
}