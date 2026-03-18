//java file creation

import java.util.Arrays;

public static heapSort{
    static String[]heap;
    static int size;
    
    public static void main(String[]args){
        // small letter test
        String[]test={"orange","apple","pear","banana","grape"};
        System.out.println("Original array:");
        System.println(Arrays.toString(test));

        //bottom-up head
        String[]arr1=Arrays.copyof(test,test.length);
        long start1=System.nanoTime();

        buildHeapBottomUp(arr1);
        heapSort();

        long end1=System.out.println("\nBOttom-up sorted: ");

        System.out.println(Arrays.toString(heap));
        System.out.println("Time: "+(end1-start1) +"ns");
        


        //TOP-DOWN HEAP

        String[]arr2=Arrays.copyOf(test,test.length);

        long start2=System.nanoTime();

        buildHeapTopDown(arr2);
        heapSort();
        

    }
}
