public class challenge01 {
    public static void main (String[] args){

        int[] numbers = {15, 45, 10, 90, 35, 120, 5};

        int largest = numbers[0];

        for (int num : numbers){
            if (num > largest){
                largest = num;
            }
    
        }
        System.out.println("The largest number in the array is: " + largest);
    }
}
