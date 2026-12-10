public class challenge02 {
    public static void main (String[] args){

        int[] numbers = {45, 12, 89, 5, 34, 2, 67};

        int smallest = numbers[0];

        for (int num : numbers){
            if (num < smallest){
                smallest = num;
            }
        }
        System.out.println("The Smallest Number in the Array is " + smallest);
    }
    
}
