public class SecondLargest {

    public int getSecondLargest(int[] arr){
     int secondLargest = -1;
     int firstLargest = -1;
     for(int i : arr){
        if(i>firstLargest){
            secondLargest = firstLargest;
            firstLargest = i;

        } else if(i>secondLargest && i!= firstLargest){
            secondLargest = i;
        }
     }
     return secondLargest;
    }
    public static void main(String[] args) {
         int[] arr = { 12, 30, 35, 20, 6};
         SecondLargest obj = new SecondLargest();
         int result = obj.getSecondLargest(arr);
         System.out.println("Second Largest : " + result);

    }
    
}
